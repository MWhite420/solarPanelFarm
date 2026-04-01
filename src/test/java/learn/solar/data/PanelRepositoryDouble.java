package learn.solar.data;

import learn.solar.models.Material;
import learn.solar.models.Panel;

import java.util.ArrayList;
import java.util.List;

public class PanelRepositoryDouble implements PanelRepository {
    private List<Panel> panels = new ArrayList<>();

    public PanelRepositoryDouble() {
        panels.add(new Panel(1, "Main", 1, 1, 2020, Material.CADMIUM_TELLURIDE, false));
        panels.add(new Panel(2, "Main", 1, 2, 2021, Material.CIGS, true));
    }

    @Override
    public List<Panel> findAll() throws DataException {
        return List.of();
    }

    @Override
    public List<Panel> findBySection(String section) throws DataException {
        List<Panel> result = new ArrayList<>();
        for(Panel  p : panels){
            if (p.getSection().equalsIgnoreCase(section)){
                result.add(p);
            }
        }
        return result;
    }

    @Override
    public Panel add(Panel panel) throws DataException {

        if (panel == null) {
            throw new DataException("Panel cannot be null.");
        }

        if (panel.getSection() == null || panel.getSection().isBlank()) {
            return null;
        }

        if (panel.getRow() <= 0 || panel.getColumn() <= 0) {
            return null;
        }

        if (panel.getInstallationYear() < 1900 || panel.getInstallationYear() > 2026) {
            return null;
        }

        if (panel.getMaterial() == null) {
            return null;
        }


        int nextId = getNextId();
        panel.setId(nextId);

        panels.add(panel);

        return panel;
    }
    private int getNextId() {
        int maxId = 0;
        for (Panel p : panels) {
            if (p.getId() > maxId) {
                maxId = p.getId();
            }
        }
        return maxId + 1;
    }

    @Override
    public boolean update(Panel panel) throws DataException {
        for(int i = 0; i< panels.size(); i++){
            if (panels.get(i).getId() == panel.getId()){
                panels.set(i, panel);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean deleteById(int id) throws DataException {
        return panels.removeIf(p -> p.getId() == id);
    }
}
