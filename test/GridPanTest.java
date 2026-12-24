import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.SwingUtilities;

public class GridPanTest {
    private static void verify(int dx, int dy) {
        SmoothCanvas canvas = new SmoothCanvas();
        canvas.setSize(200, 200);
        canvas.dispatchEvent(new MouseEvent(canvas, MouseEvent.MOUSE_PRESSED, 0, 0, 0, 0, 1, false));
        canvas.dispatchEvent(new MouseEvent(canvas, MouseEvent.MOUSE_DRAGGED, 0, 0, dx, dy, 0, false));
        BufferedImage image = new BufferedImage(200, 200, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        canvas.paint(g);
        g.dispose();
        int grid = new Color(225, 225, 225).getRGB();
        if (image.getRGB(50, 27) != grid || image.getRGB(27, 50) != grid) {
            throw new AssertionError("Missing grid at offset " + dx + ", " + dy);
        }
        if (image.getRGB(27, 27) != canvas.getBackground().getRGB()) {
            throw new AssertionError("Unexpected line between grid points");
        }
    }

    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            verify(0, 0);
            verify(5000, -5000);
            verify(-5000, 5000);
        });
    }
}
