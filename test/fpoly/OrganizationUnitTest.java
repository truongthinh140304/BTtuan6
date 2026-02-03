package fpoly;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.ErrorCollector;
import org.hamcrest.CoreMatchers;

/**
 * Test case kiểm thử cho màn hình Add Organization Unit
 * 
 * Yêu cầu:
 * - Form có kết nối với cơ sở dữ liệu
 * - Có kích bản kiểm thử rõ ràng
 * - Test case phải bao phủ tất cả các trường hợp
 * - Báo cáo, Bảng tóm tắt lỗi phải rõ ràng, dễ dàng tái lập
 */
public class OrganizationUnitTest {

    @Rule
    public ErrorCollector errorCollector = new ErrorCollector();

    // ===== TEST CASE 1: Nhập đầy đủ thông tin hợp lệ =====
    @Test
    public void testCreateOrganizationUnit_AllFieldsValid() {
        // Arrange
        String unitId = "OU001";
        String name = "IT Department";
        String description = "Information Technology Department";
        String organization = "Organization";

        // Act
        OrganizationUnit unit = new OrganizationUnit(unitId, name, description, organization);

        // Assert
        assertNotNull("Organization Unit should not be null", unit);
        assertEquals("Unit ID should match", unitId, unit.getUnitId());
        assertEquals("Name should match", name, unit.getName());
        assertEquals("Description should match", description, unit.getDescription());
        assertEquals("Organization should match", organization, unit.getOrganization());
    }

    // ===== TEST CASE 2: Nhập thiếu trường bắt buộc Name =====
    @Test(expected = IllegalArgumentException.class)
    public void testCreateOrganizationUnit_NameIsNull() {
        // Arrange & Act
        new OrganizationUnit("OU002", null, "Description", "Organization");

        // Assert: Exception expected
        fail("Should throw IllegalArgumentException when name is null");
    }

    // ===== TEST CASE 3: Name là chuỗi rỗng =====
    @Test(expected = IllegalArgumentException.class)
    public void testCreateOrganizationUnit_NameIsEmpty() {
        // Arrange & Act
        new OrganizationUnit("OU003", "", "Description", "Organization");

        // Assert: Exception expected
        fail("Should throw IllegalArgumentException when name is empty");
    }

    // ===== TEST CASE 4: Name chỉ có khoảng trắng =====
    @Test(expected = IllegalArgumentException.class)
    public void testCreateOrganizationUnit_NameIsWhitespace() {
        // Arrange & Act
        new OrganizationUnit("OU004", "   ", "Description", "Organization");

        // Assert: Exception expected
        fail("Should throw IllegalArgumentException when name is whitespace");
    }

    // ===== TEST CASE 5: Không nhập Unit Id (trường không bắt buộc) =====
    @Test
    public void testCreateOrganizationUnit_UnitIdIsNull() {
        // Arrange & Act
        OrganizationUnit unit = new OrganizationUnit(null, "HR Department", "Human Resources", "Organization");

        // Assert
        assertNotNull("Organization Unit should be created", unit);
        assertNull("Unit ID can be null", unit.getUnitId());
        assertEquals("Name should be set", "HR Department", unit.getName());
    }

    // ===== TEST CASE 6: Không nhập Description (trường không bắt buộc) =====
    @Test
    public void testCreateOrganizationUnit_DescriptionIsNull() {
        // Arrange & Act
        OrganizationUnit unit = new OrganizationUnit("OU006", "Finance Department", null, "Organization");

        // Assert
        assertNotNull("Organization Unit should be created", unit);
        assertNull("Description can be null", unit.getDescription());
        assertEquals("Name should be set", "Finance Department", unit.getName());
    }

    // ===== TEST CASE 7: Kiểm tra lưu vào database thành công =====
    @Test
    public void testSaveOrganizationUnit_Success() {
        // Arrange
        OrganizationUnit unit = new OrganizationUnit("OU007", "Marketing Department", "Marketing Team", "Organization");

        // Act
        boolean result = unit.save();

        // Assert
        assertTrue("Save operation should succeed", result);
    }

    // ===== TEST CASE 8: Kiểm tra Setter cho Name hợp lệ =====
    @Test
    public void testSetName_Valid() {
        // Arrange
        OrganizationUnit unit = new OrganizationUnit("OU008", "Old Name", "Description", "Organization");

        // Act
        unit.setName("New Department Name");

        // Assert
        assertEquals("Name should be updated", "New Department Name", unit.getName());
    }

    // ===== TEST CASE 9: Kiểm tra Setter cho Name không hợp lệ =====
    @Test(expected = IllegalArgumentException.class)
    public void testSetName_Invalid() {
        // Arrange
        OrganizationUnit unit = new OrganizationUnit("OU009", "Valid Name", "Description", "Organization");

        // Act
        unit.setName("");

        // Assert: Exception expected
        fail("Should throw IllegalArgumentException when setting empty name");
    }

    // ===== TEST CASE 10: Kiểm tra tất cả trường với ErrorCollector =====
    @Test
    public void testOrganizationUnit_AllFields_ErrorCollector() {
        // Arrange
        OrganizationUnit unit = new OrganizationUnit("OU010", "Sales Department", "Sales and Marketing",
                "Organization");

        // Act & Assert - Thu thập tất cả lỗi nếu có
        errorCollector.checkThat("Unit ID should not be null", unit.getUnitId(), CoreMatchers.notNullValue());
        errorCollector.checkThat("Unit ID should be OU010", unit.getUnitId(), CoreMatchers.is("OU010"));
        errorCollector.checkThat("Name should not be null", unit.getName(), CoreMatchers.notNullValue());
        errorCollector.checkThat("Name should be Sales Department", unit.getName(),
                CoreMatchers.is("Sales Department"));
        errorCollector.checkThat("Description should match", unit.getDescription(),
                CoreMatchers.is("Sales and Marketing"));
        errorCollector.checkThat("Organization should match", unit.getOrganization(), CoreMatchers.is("Organization"));
    }

    // ===== TEST CASE 11: Kiểm tra tên dài =====
    @Test
    public void testCreateOrganizationUnit_LongName() {
        // Arrange
        String longName = "Department of International Business Development and Strategic Partnerships Management";

        // Act
        OrganizationUnit unit = new OrganizationUnit("OU011", longName, "Description", "Organization");

        // Assert
        assertNotNull("Unit should be created with long name", unit);
        assertEquals("Long name should be saved correctly", longName, unit.getName());
    }

    // ===== TEST CASE 12: Kiểm tra ký tự đặc biệt trong tên =====
    @Test
    public void testCreateOrganizationUnit_SpecialCharactersInName() {
        // Arrange
        String specialName = "IT & Support @#$%";

        // Act
        OrganizationUnit unit = new OrganizationUnit("OU012", specialName, "Description", "Organization");

        // Assert
        assertNotNull("Unit should be created with special characters", unit);
        assertEquals("Special characters should be preserved", specialName, unit.getName());
    }

    // ===== TEST CASE 13: Kiểm tra toString() =====
    @Test
    public void testToString() {
        // Arrange
        OrganizationUnit unit = new OrganizationUnit("OU013", "Test Unit", "Test Description", "Organization");

        // Act
        String result = unit.toString();

        // Assert
        assertNotNull("toString should not return null", result);
        assertTrue("toString should contain unitId", result.contains("OU013"));
        assertTrue("toString should contain name", result.contains("Test Unit"));
        assertTrue("toString should contain description", result.contains("Test Description"));
    }

    // ===== TEST CASE 14: Kiểm tra cập nhật Description =====
    @Test
    public void testUpdateDescription() {
        // Arrange
        OrganizationUnit unit = new OrganizationUnit("OU014", "Unit Name", "Old Description", "Organization");

        // Act
        unit.setDescription("Updated Description");

        // Assert
        assertEquals("Description should be updated", "Updated Description", unit.getDescription());
    }

    // ===== TEST CASE 15: Kiểm tra cập nhật Unit ID =====
    @Test
    public void testUpdateUnitId() {
        // Arrange
        OrganizationUnit unit = new OrganizationUnit("OU015", "Unit Name", "Description", "Organization");

        // Act
        unit.setUnitId("OU015-UPDATED");

        // Assert
        assertEquals("Unit ID should be updated", "OU015-UPDATED", unit.getUnitId());
    }
}
