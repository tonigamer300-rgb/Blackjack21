import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class CardImageLoader {
    
    public static ImageIcon load(String filename, int width, int height) {
        try {

            BufferedImage image = ImageIO.read(new File("assets/cards/" + filename));
            Image scaled = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load image: " + filename, e);
        }

    }

}
