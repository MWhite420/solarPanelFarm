package learn.solar.data;

import learn.solar.models.Material;
import learn.solar.models.Panel;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PanelFileRepository implements PanelRepository {

    private final String filePath;
    private static final String HEADER = "id,section,row,column,installationYear,material,tracking";
    private static final String DELIMITER = ",";
    private static final String DELIMITER_REPLACEMENT = ";";

    public PanelFileRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public List<Panel> findAll() throws DataException {
        List<Panel> result = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            reader.readLine(); // skip header
            for (String line = reader.readLine(); line != null; line = reader.readLine()) {
                Panel panel = deserialize(line);
                if (panel != null) {
                    result.add(panel);
                }
            }
        } catch (FileNotFoundException ex) {
            // file not found: return empty list
        } catch (IOException ex) {
            throw new DataException(ex.getMessage());
        }
        return result;
    }

    @Override
    public List<Panel> findBySection(String section) throws DataException {
        List<Panel> all = findAll();
        List<Panel> result = new ArrayList<>();
        for (Panel panel : all) {
            if (panel.getSection().equalsIgnoreCase(section)) {
                result.add(panel);
            }
        }
        return result;
    }

    @Override
    public Panel add(Panel panel) throws DataException {
        if (panel == null) {
            throw new DataException("Panel cannot be null.");
        }

        // Validation
        if (panel.getSection() == null || panel.getSection().isBlank()) return null;
        if (panel.getRow() <= 0 || panel.getColumn() <= 0) return null;
        if (panel.getInstallationYear() < 1900 || panel.getInstallationYear() > 2026) return null;
        if (panel.getMaterial() == null) return null;

        panel.setSection(panel.getSection().replace(",",""));


        List<Panel> panels = findAll();
        int nextId = getNextId(panels);
        panel.setId(nextId);

        panels.add(panel);
        writeToFile(panels);

        return panel;
    }

    private void writeToFile(List<Panel> panels) throws DataException {
        writeAll(panels);

    }


    @Override
    public boolean update(Panel panel) throws DataException {
        List<Panel> all = findAll();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getId() == panel.getId()) {
                all.set(i, panel);
                writeAll(all);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean deleteById(int id) throws DataException {
        List<Panel> all = findAll();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getId() == id) {
                all.remove(i);
                writeAll(all);
                return true;
            }
        }
        return false;
    }

    private int getNextId(List<Panel> panels) {
        int maxId = 0;
        for (Panel p : panels) {
            maxId = Math.max(maxId, p.getId());
        }
        return maxId + 1;
    }

    private void writeAll(List<Panel> panels) throws DataException {
        try (PrintWriter writer = new PrintWriter(filePath)) {
            writer.println(HEADER);
            for (Panel p : panels) {
                writer.println(serialize(p));
            }
        } catch (IOException ex) {
            throw new DataException(ex.getMessage());
        }
    }

    private String serialize(Panel panel) {
        return String.format("%d,%s,%d,%d,%d,%s,%b",
                panel.getId(),
                clean(panel.getSection()),
                panel.getRow(),
                panel.getColumn(),
                panel.getInstallationYear(),
                panel.getMaterial().name(),
                panel.isTracking());
    }

    private Panel deserialize(String line) {
        String[] fields = line.split(DELIMITER, -1);
        if (fields.length == 7) {
            Panel panel = new Panel();
            panel.setId(Integer.parseInt(fields[0]));
            panel.setSection(restore(fields[1]));
            panel.setRow(Integer.parseInt(fields[2]));
            panel.setColumn(Integer.parseInt(fields[3]));
            panel.setInstallationYear(Integer.parseInt(fields[4]));
            panel.setMaterial(Material.valueOf(fields[5]));
            panel.setTracking(Boolean.parseBoolean(fields[6]));
            return panel;
        }
        return null;
    }

    private String clean(String value) {
        return value.replace(DELIMITER, DELIMITER_REPLACEMENT);
    }

    private String restore(String value) {
        return value.replace(DELIMITER_REPLACEMENT, DELIMITER);
    }
}