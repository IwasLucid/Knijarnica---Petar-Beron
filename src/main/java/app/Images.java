/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

/**
 *
 * @author gogo0
 */
public class Images {
      public static ImageIcon load(String fileName, int width, int height) {
        URL url = Images.class.getResource("/images/" + fileName);
        if (url == null) {
            url = Images.class.getResource("/images/default.png");
        }
        if (url == null) {
            return null;
        }
        Image image = new ImageIcon(url).getImage();
        return new ImageIcon(image.getScaledInstance(width, height, Image.SCALE_SMOOTH));
    }
}
