package cm.connect.technology.lotostudio.customers.dto;

import cm.connect.technology.lotostudio.customers.entities.RoleItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GroupRoleItemDto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String group;

    private List<RoleItem> items;
}
