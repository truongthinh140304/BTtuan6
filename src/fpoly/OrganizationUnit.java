package fpoly;

public class OrganizationUnit {
    private String unitId;
    private String name;
    private String description;
    private String organization;

    public OrganizationUnit(String unitId, String name, String description, String organization) {
        // Kiểm tra trường bắt buộc
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }

        this.unitId = unitId;
        this.name = name;
        this.description = description;
        this.organization = organization;
    }

    // Getters
    public String getUnitId() {
        return unitId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getOrganization() {
        return organization;
    }

    // Setters
    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    // Phương thức lưu vào database (giả lập)
    public boolean save() {
        // Giả lập kết nối database
        if (this.name == null || this.name.trim().isEmpty()) {
            return false;
        }
        // Giả lập lưu thành công
        return true;
    }

    @Override
    public String toString() {
        return "OrganizationUnit{" +
                "unitId='" + unitId + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", organization='" + organization + '\'' +
                '}';
    }
}
