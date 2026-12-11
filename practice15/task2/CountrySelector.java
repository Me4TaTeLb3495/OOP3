package practice15.task2;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

/** Выбор страны из JComboBox и вывод краткой справки о ней. */
public class CountrySelector extends JFrame {
    private final Country[] countries = {
            new Country("Australia", "Канберра", "австралийский доллар", "Материк и государство в Южном полушарии."),
            new Country("China", "Пекин", "юань", "Страна с одной из древнейших непрерывных культур."),
            new Country("England", "Лондон", "фунт стерлингов", "Историческая область на острове Великобритания."),
            new Country("Russia", "Москва", "российский рубль", "Крупнейшая по площади страна мира.")
    };

    private final JTextArea details = new JTextArea(5, 28);

    public CountrySelector() {
        super("Справочник стран");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JComboBox<Country> countryList = new JComboBox<>(countries);
        countryList.addActionListener((ActionEvent event) -> showCountry((Country) countryList.getSelectedItem()));

        JPanel top = new JPanel();
        top.add(new JLabel("Выберите страну:"));
        top.add(countryList);
        add(top, BorderLayout.NORTH);

        details.setEditable(false);
        details.setLineWrap(true);
        details.setWrapStyleWord(true);
        details.setFocusable(false);
        add(new JScrollPane(details), BorderLayout.CENTER);
        details.setPreferredSize(new Dimension(340, 125));

        showCountry(countries[0]);
        pack();
        setLocationRelativeTo(null);
    }

    private void showCountry(Country country) {
        if (country == null) return;
        details.setText("Страна: " + country.name
                + "\nСтолица: " + country.capital
                + "\nВалюта: " + country.currency
                + "\nИнтересный факт: " + country.fact);
        details.setCaretPosition(0);
    }

    private static class Country {
        private final String name;
        private final String capital;
        private final String currency;
        private final String fact;

        private Country(String name, String capital, String currency, String fact) {
            this.name = name;
            this.capital = capital;
            this.currency = currency;
            this.fact = fact;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CountrySelector().setVisible(true));
    }
}
