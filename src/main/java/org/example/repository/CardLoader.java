package org.example.repository;

import org.example.entities.CardEntity;
import org.example.entities.enums.Category;
import org.example.entities.enums.Styles;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CardLoader {

    public static List<CardEntity> loadCardsFromResources(String fileName) {
        List<CardEntity> cards = new ArrayList<>();

        // O segredo está aqui: buscar o arquivo através do ClassLoader
        try (InputStream is = CardLoader.class.getClassLoader().getResourceAsStream(fileName)) {

            if (is == null) {
                throw new IllegalArgumentException("Arquivo não encontrado no resources: " + fileName);
            }

            try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue; // Pula linhas vazias

                    String[] v = line.split(";");

                    Long id = Long.parseLong(v[0]);
                    String name = v[1];
                    String image = v[2];
                    String desc = v[3];
                    Styles style = Styles.valueOf(v[4].toUpperCase());
                    Integer atk = Integer.parseInt(v[5]);
                    Integer def = Integer.parseInt(v[6]);
                    Category category = Category.valueOf(v[7].toUpperCase());

                    cards.add(new CardEntity(id, image, name, desc, style, atk, def, category));
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao carregar cartas do resources: " + e.getMessage());
        }

        return cards;
    }
}