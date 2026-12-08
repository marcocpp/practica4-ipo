import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

/**
 * Herramienta auxiliar (no forma parte de la aplicación): genera las banderas y las
 * portadas internacionalizadas de la carpeta dist/img/.
 * Uso: java herramientas/GenerarImagenes.java dist/img
 */
public class GenerarImagenes {

    public static void main(String[] a) throws Exception {
        File dir = new File(a.length > 0 ? a[0] : "dist/img");
        dir.mkdirs();
        ImageIO.write(banderaEs(), "png", new File(dir, "bandera_es.png"));
        ImageIO.write(banderaEn(), "png", new File(dir, "bandera_en.png"));
        ImageIO.write(portada("BIENVENIDO", "Gestión de Técnicos", "Servicio técnico · Registro de personal"),
                "png", new File(dir, "portada_es.png"));
        ImageIO.write(portada("WELCOME", "Technician Management", "Technical service · Staff register"),
                "png", new File(dir, "portada_en.png"));
    }

    static Graphics2D g(BufferedImage im) {
        Graphics2D g = im.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        return g;
    }

    static BufferedImage banderaEs() {
        BufferedImage im = new BufferedImage(150, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = g(im);
        g.setColor(new Color(0xAA151B));
        g.fillRect(0, 0, 150, 100);
        g.setColor(new Color(0xF1BF00));
        g.fillRect(0, 25, 150, 50);
        g.dispose();
        return im;
    }

    static BufferedImage banderaFr() {
        BufferedImage im = new BufferedImage(150, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = g(im);
        g.setColor(new Color(0x002654));
        g.fillRect(0, 0, 50, 100);
        g.setColor(Color.WHITE);
        g.fillRect(50, 0, 50, 100);
        g.setColor(new Color(0xCE1126));
        g.fillRect(100, 0, 50, 100);
        g.dispose();
        return im;
    }

    /** Union Jack en proporción 2:1 (coordenadas 60x30 escaladas). */
    static BufferedImage banderaEn() {
        int w = 200, h = 100;
        BufferedImage im = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = g(im);
        double s = w / 60.0;
        g.scale(s, s);
        g.setClip(0, 0, 60, 30);
        g.setColor(new Color(0x012169));
        g.fillRect(0, 0, 60, 30);
        g.setStroke(new BasicStroke(6f));
        g.setColor(Color.WHITE);
        g.draw(new Line2D.Double(0, 0, 60, 30));
        g.draw(new Line2D.Double(60, 0, 0, 30));
        // diagonales rojas "contracambiadas": trazo de 4 recortado a medio lado de cada diagonal
        Area clip = new Area();
        int[][] tri = {{30, 15, 60, 15, 60, 30}, {30, 15, 30, 30, 0, 30}, {30, 15, 0, 15, 0, 0}, {30, 15, 30, 0, 60, 0}};
        for (int[] c : tri) {
            clip.add(new Area(new Polygon(new int[] {c[0], c[2], c[4]}, new int[] {c[1], c[3], c[5]}, 3)));
        }
        g.setClip(clip);
        g.setColor(new Color(0xC8102E));
        g.setStroke(new BasicStroke(4f));
        g.draw(new Line2D.Double(0, 0, 60, 30));
        g.draw(new Line2D.Double(60, 0, 0, 30));
        g.setClip(0, 0, 60, 30);
        g.setColor(Color.WHITE);
        g.fillRect(25, 0, 10, 30);
        g.fillRect(0, 10, 60, 10);
        g.setColor(new Color(0xC8102E));
        g.fillRect(27, 0, 6, 30);
        g.fillRect(0, 12, 60, 6);
        g.dispose();
        return im;
    }

    static BufferedImage portada(String saludo, String titulo, String subtitulo) {
        int w = 640, h = 300;
        BufferedImage im = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = g(im);
        g.setClip(new RoundRectangle2D.Double(0, 0, w, h, 28, 28));
        g.setPaint(new GradientPaint(0, 0, new Color(0x123A63), w, h, new Color(0x1F6F8B)));
        g.fillRect(0, 0, w, h);

        // rejilla técnica suave
        g.setColor(new Color(255, 255, 255, 18));
        for (int x = 0; x < w; x += 24) g.drawLine(x, 0, x, h);
        for (int y = 0; y < h; y += 24) g.drawLine(0, y, w, y);

        // engranaje
        int gx = 522, gy = 150;
        Shape eng = engranaje(gx, gy, 92, 70, 12);
        g.setColor(new Color(255, 255, 255, 40));
        g.fill(eng);
        g.setColor(new Color(255, 255, 255, 120));
        g.setStroke(new BasicStroke(3f));
        g.draw(eng);

        // llave fija en una sola pieza: cabeza + mango, con la boca abierta en el eje
        Shape llave = llave();
        AffineTransform at = g.getTransform();
        g.translate(gx, gy);
        g.rotate(Math.toRadians(45));          // cabeza arriba a la derecha, mango abajo a la izquierda
        g.translate(5, 6);                     // sombra
        g.setColor(new Color(0, 0, 0, 70));
        g.fill(llave);
        g.translate(-5, -6);
        g.setPaint(new GradientPaint(-30, 0, new Color(0xFFD25E), 30, 0, new Color(0xE29A14)));
        g.fill(llave);
        g.setColor(new Color(0x9C6408));
        g.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(llave);
        g.setColor(new Color(255, 255, 255, 110));    // brillo a lo largo del mango
        g.fill(new RoundRectangle2D.Double(-8, -34, 5, 112, 5, 5));
        g.setTransform(at);

        // textos
        g.setColor(new Color(0xF2B134));
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        g.drawString(espaciado(saludo), 40, 92);
        g.setColor(Color.WHITE);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, ajustar(g, titulo, 40, 365)));
        g.drawString(titulo, 38, 150);
        g.setColor(new Color(255, 255, 255, 210));
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 17));
        g.drawString(subtitulo, 40, 186);
        g.setColor(new Color(0xF2B134));
        g.fillRect(40, 208, 64, 5);
        g.dispose();
        return im;
    }

    static int ajustar(Graphics2D g, String s, int tam, int max) {
        while (tam > 18 && g.getFontMetrics(new Font(Font.SANS_SERIF, Font.BOLD, tam)).stringWidth(s) > max) tam--;
        return tam;
    }

    static String espaciado(String s) {
        StringBuilder b = new StringBuilder();
        for (char c : s.toCharArray()) b.append(c).append(' ');
        return b.toString().trim();
    }

    /** Llave fija vertical, centrada en el origen: cabeza arriba (y negativa), mango abajo. */
    static Shape llave() {
        Area a = new Area(new Ellipse2D.Double(-36, -108, 72, 72));            // cabeza (centro y=-72)
        a.add(new Area(new Polygon(new int[] {-24, 24, 15, -15},               // cuello que une cabeza y mango
                new int[] {-52, -52, -28, -28}, 4)));
        a.add(new Area(new RoundRectangle2D.Double(-15, -40, 30, 146, 30, 30))); // mango
        a.subtract(new Area(new RoundRectangle2D.Double(-14, -122, 28, 58, 12, 12))); // boca abierta
        a.subtract(new Area(new Ellipse2D.Double(-7, 82, 14, 14)));             // agujero del mango
        return a;
    }

    static Shape engranaje(double cx, double cy, double rExt, double rInt, int dientes) {
        Polygon p = new Polygon();
        int pasos = dientes * 4;
        for (int i = 0; i < pasos; i++) {
            double ang = 2 * Math.PI * i / pasos;
            double r = (i % 4 == 0 || i % 4 == 1) ? rExt : rInt;
            p.addPoint((int) Math.round(cx + r * Math.cos(ang)), (int) Math.round(cy + r * Math.sin(ang)));
        }
        Area a = new Area(p);
        a.subtract(new Area(new Ellipse2D.Double(cx - 28, cy - 28, 56, 56)));
        return a;
    }
}
