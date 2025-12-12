import java.util.ArrayList;
import javax.swing.*;

public class BooksOptionPane {
    public static void main(String[] args) {
        ArrayList<String> Books = new ArrayList<>();
        Books.add("Refaat");
        Books.add("Ebrahim");
        Books.add("Adel");
        Books.add("super");
        Books.add("hero");
        Books.add("home");
        Books.add("bro");
        Books.add("code");
        Books.add("java");
        Books.add("python");
        Books.add("kkk");
        Books.add("ISIS");
        Books.add("gnosis");
        Books.add("ignis");
        Books.add("sephira");
        Books.add("the unexpected virtue of ignorance");
        Books.add("book of the great sun of gnosis");
        Books.add("talbees iblis fee tafsir al ahadith");
        Books.add("taking the world by donkey");

        // 1️⃣ Create JTextArea with scroll
        JTextArea textArea = new JTextArea(String.join("\n", Books));
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new java.awt.Dimension(400, 300));


        // 3️⃣ Show everything in a JOptionPane
        JOptionPane.showMessageDialog(null, scrollPane, "Books List", JOptionPane.INFORMATION_MESSAGE);
    }
}
