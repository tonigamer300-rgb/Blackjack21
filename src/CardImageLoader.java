
import javax.swing.ImageIcon;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class CardImageLoader {

    private static final String CARD_PATH = "assets/cards/";

    public static ImageIcon load(Card card, int width, int height) {
        String filename = getFilename(card);

        return loadImage(filename, width, height);
    }

    public static ImageIcon loadBack(int width, int height) {
        return loadImage("card_back.png", width, height);
    }

    private static String getFilename(Card card) {
        String rank;

        switch (card.getRank()) {
            case Two: rank = "2"; break;
            case Three: rank = "3"; break;
            case Four: rank = "4"; break;
            case Five: rank = "5"; break;
            case Six: rank = "6"; break;
            case Seven: rank = "7"; break;
            case Eight: rank = "8"; break;
            case Nine: rank = "9"; break;
            case Ten: rank = "10"; break;
            case Jack: rank = "jack"; break;
            case Queen: rank = "queen"; break;
            case King: rank = "king"; break;
            case Ace: rank = "ace"; break;
            default:
                throw new IllegalArgumentException("Unknown card rank");
        }

        String suit = card.getSuit().name().toLowerCase();

        return rank + "_of_" + suit + ".png";
    }

    private static ImageIcon loadImage(String filename, int width, int height) {
        File file = new File(CARD_PATH + filename);

        try {
            BufferedImage image = ImageIO.read(file);

            if (image == null) {
                throw new IOException("Unsupported image format");
            }

            Image scaled = image.getScaledInstance(
                width,
                height,
                Image.SCALE_SMOOTH
            );

            return new ImageIcon(scaled);

        } catch (IOException e) {
            throw new RuntimeException(
                "Could not load card image: " + file.getPath(), e
            );
        }
    }
}
