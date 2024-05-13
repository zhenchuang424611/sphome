package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysRoles;
import com.ruoyi.common.core.domain.entity.SysUsers;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.service.ISysRolesService;
import com.ruoyi.system.service.ISysUsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/system/users")
public class SysUsersController extends BaseController
{
    @Autowired
    private ISysUsersService sysUsersService;

    @Autowired
    private ISysRolesService sysRolesService;


    /**
     * 获取用户列表
     *
     */
    @PreAuthorize("@ss.hasPermi('system:user:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysUsers user){
        startPage();
        List<SysUsers> list = sysUsersService.selectSysUsersList(user);
        return getDataTable(list);
    }

    @Log(title = "用户管理", businessType = BusinessType.EXPORT)
    @PreAuthorize("@ss.hasPermi('system:user:export')")
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysUsers user){
        List<SysUsers> list = sysUsersService.selectSysUsersList(user);
        ExcelUtil<SysUsers> util = new ExcelUtil<>(SysUsers.class);
        util.exportExcel(response, list, "用户数据");
    }

    @Log(title = "用户管理", businessType = BusinessType.IMPORT)
    @PreAuthorize("@ss.hasPermi('system:user:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception{
        ExcelUtil<SysUsers> util = new ExcelUtil<>(SysUsers.class);
        List<SysUsers> userList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = sysUsersService.importUser(userList, updateSupport, operName);
        return success(message);
    }

    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<SysUsers> util = new ExcelUtil<>(SysUsers.class);
        util.importTemplateExcel(response, "用户数据");
    }

    /**
     * 根据用户编号获取详细信息:目前获取用户的角色信息，再由角色信息获取权限
     */
    @PreAuthorize("@ss.hasPermi('system:user:query')")
    @GetMapping(value = {"/", "/{userId}"})
    public AjaxResult getInfo(@PathVariable(value = "userId", required = false) Long userId){
        sysUsersService.checkUserDataScope(userId);
        AjaxResult ajax = AjaxResult.success();
        List<SysRoles> roles = sysRolesService.selectSysRolesAll();
        ajax.put("roles", SysUsers.isAdmin(userId) ? roles : roles.stream().filter(r -> !r.isAdmin()).collect(Collectors.toList()));
        if (StringUtils.isNotNull(userId))
        {
            SysUsers sysUser = sysUsersService.selectSysUsersByID(userId);
            ajax.put(AjaxResult.DATA_TAG, sysUser);
            ajax.put("roleIds", sysUser.getRoles().stream().map(SysRoles::getID).collect(Collectors.toList()));
        }
        return ajax;
    }



}
