package learn.solar.domain;

import learn.solar.data.DataException;
import learn.solar.data.PanelRepository;
import learn.solar.models.Panel;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class PanelService {

    private final PanelRepository repository;

    public PanelService(PanelRepository repository) {
        this.repository = repository;
    }

    public List<String> findAllSections() throws DataException {
        List<Panel> all = repository.findAll();
        List<String> sections = new ArrayList<>();

        for (Panel panel : all) {
            if (!sections.contains(panel.getSection())) {
                sections.add(panel.getSection());
            }
        }

        return sections;
    }

    public List<Panel> findBySection(String section) throws DataException {
        return repository.findBySection(section);
    }

    public PanelResult add(Panel panel) throws DataException{
        PanelResult result = validate(panel);
        if(!result.isSuccess()) return result;

        //check duplicate
        List<Panel> existing = repository.findBySection(panel.getSection());
        for (Panel p : existing){
            if (p.getSection().equalsIgnoreCase(panel.getSection())
                    && p.getRow() == panel.getRow()
                    && p.getColumn() == panel.getColumn()) {
                result.addMessage("Duplicate Panel");
                return result;
            }
        }
        panel = repository.add(panel);
        result.setPanel(panel);
        return result;
    }


    public PanelResult update(Panel panel) throws DataException {
        PanelResult result = validate(panel);
        if(!result.isSuccess()) return result;

        if(!repository.update(panel)){
            result.addMessage("Panel not found.");
            return result;
        }
        result.setPanel(panel);
        return result;
    }
    public boolean deleteById(int id) throws DataException {
        return repository.deleteById(id);
    }

    private PanelResult validate(Panel panel){
        PanelResult result = new PanelResult();

        if(panel == null){
            result.addMessage("Panel cannot be empty.");
            return result;
        }
        if(panel.getSection() == null || panel.getSection().isBlank()){
            result.addMessage("Section is required.");
        }
        if(panel.getRow() < 1||  panel.getRow() > 250){
            result.addMessage("Row must [1-250].");
        }
        if(panel.getColumn() < 1 || panel.getColumn() >250){
            result.addMessage("Column must be [1-250].");
        }
        if(panel.getInstallationYear() > Year.now().getValue()){
            result.addMessage("The year must be in the past.");
        }
        if(panel.getMaterial() == null){
            result.addMessage("Material is required");
        }
        return result;
    }



}
