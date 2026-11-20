package registry;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The six {@code pokeblock_*} cube blocks: every face must show a fully opaque area of its texture, and
 * the {@code particle} texture must be fully opaque too. Vanilla break/walk/fall particles draw a random
 * quarter of the particle texture, so any transparent area there turns into invisible particles. These
 * blocks used to point every face and the particle at one 64x64 cube-net texture that was ~60% empty,
 * which made about a third of their particles invisible.
 */
class PokeBlockTexturesTest {

	private static final List<String> FACES = List.of("down", "up", "north", "south", "west", "east");

	@Test
	void everyFaceAndTheParticleTextureAreOpaque() throws Exception {
		URL url = PokeBlockTexturesTest.class.getResource("/assets/pokeblocks/models/block");
		assertNotNull(url, "bundled block models must be on the test classpath");
		List<Path> models;
		try (var stream = Files.list(Path.of(url.toURI()))) {
			models = new ArrayList<>(stream.filter(p -> p.getFileName().toString().startsWith("pokeblock_")).toList());
		}
		assertEquals(6, models.size(), "expected the six pokeblock models, found " + models);

		List<String> problems = new ArrayList<>();
		for (Path file : models) {
			String name = file.getFileName().toString();
			JsonObject model = JsonParser.parseString(Files.readString(file)).getAsJsonObject();
			JsonObject textures = model.getAsJsonObject("textures");

			String particle = resolve(textures, "#particle");
			if (particle == null) {
				problems.add(name + ": no particle texture");
			} else {
				int transparent = transparentPixels(load(particle), new int[]{0, 0, 16, 16});
				if (transparent > 0) problems.add(name + ": particle texture " + particle + " has " + transparent + " transparent pixels");
			}

			for (Map.Entry<String, int[]> face : faces(model).entrySet()) {
				String texture = resolve(textures, face.getKey().split("=")[1]);
				String faceName = face.getKey().split("=")[0];
				if (texture == null) {
					problems.add(name + ": face " + faceName + " has no texture");
					continue;
				}
				int transparent = transparentPixels(load(texture), face.getValue());
				if (transparent > 0) problems.add(name + ": face " + faceName + " shows " + transparent + " transparent pixels of " + texture);
			}
		}
		assertTrue(problems.isEmpty(), String.join("\n", problems));
	}

	/**
	 * Face name + texture reference ("north=#north") to its uv. Explicit elements are read as written; a
	 * model without elements must inherit vanilla's {@code block/cube}, whose six faces use {@code #<face>}
	 * over the full texture.
	 */
	private static Map<String, int[]> faces(JsonObject model) {
		Map<String, int[]> out = new java.util.LinkedHashMap<>();
		if (model.has("elements")) {
			JsonObject faces = model.getAsJsonArray("elements").get(0).getAsJsonObject().getAsJsonObject("faces");
			for (String face : FACES) {
				assertTrue(faces.has(face), "missing face " + face);
				JsonObject f = faces.getAsJsonObject(face);
				int[] uv = {0, 0, 16, 16};
				if (f.has("uv")) {
					for (int i = 0; i < 4; i++) uv[i] = f.getAsJsonArray("uv").get(i).getAsInt();
				}
				out.put(face + "=" + f.get("texture").getAsString(), uv);
			}
		} else {
			String parent = model.get("parent").getAsString();
			assertTrue(parent.equals("minecraft:block/cube") || parent.equals("block/cube"),
					"a pokeblock model without elements must use block/cube, not " + parent);
			for (String face : FACES) out.put(face + "=#" + face, new int[]{0, 0, 16, 16});
		}
		return out;
	}

	/** Follows "#var" references through the model's texture map to a "namespace:path" texture id. */
	private static String resolve(JsonObject textures, String ref) {
		for (int depth = 0; ref != null && ref.startsWith("#") && depth < 8; depth++) {
			String key = ref.substring(1);
			ref = textures.has(key) ? textures.get(key).getAsString() : null;
		}
		return ref;
	}

	private static BufferedImage load(String textureId) throws Exception {
		String[] parts = textureId.split(":");
		String path = "/assets/" + parts[0] + "/textures/" + parts[1] + ".png";
		try (InputStream in = PokeBlockTexturesTest.class.getResourceAsStream(path)) {
			assertNotNull(in, "missing texture " + path);
			return ImageIO.read(in);
		}
	}

	/** Transparent pixels inside a uv rectangle (0-16 units over the whole image). */
	private static int transparentPixels(BufferedImage image, int[] uv) {
		int x0 = uv[0] * image.getWidth() / 16, x1 = uv[2] * image.getWidth() / 16;
		int y0 = uv[1] * image.getHeight() / 16, y1 = uv[3] * image.getHeight() / 16;
		int count = 0;
		for (int y = Math.min(y0, y1); y < Math.max(y0, y1); y++) {
			for (int x = Math.min(x0, x1); x < Math.max(x0, x1); x++) {
				if ((image.getRGB(x, y) >>> 24) == 0) count++;
			}
		}
		return count;
	}
}
