package com.ruoyi.domain;

import com.ruoyi.common.core.domain.BaseEntity;

import java.util.List;

public class SpecialServerInfoDto extends BaseEntity {
    private Long serverId;

    private String serverName;

    private List<SpecialServerInfo> list;

    public Long getServerId() {
        return serverId;
    }

    public void setServerId(Long serverId) {
        this.serverId = serverId;
    }

    public String getServerName() {
        return serverName;
    }

    public void setServerName(String serverName) {
        this.serverName = serverName;
    }

    public List<SpecialServerInfo> getList() {
        return list;
    }

    public void setList(List<SpecialServerInfo> list) {
        this.list = list;
    }

    public SpecialServerInfoDto(Long serverId, String serverName, List<SpecialServerInfo> list) {
        this.serverId = serverId;
        this.serverName = serverName;
        this.list = list;
    }

    public SpecialServerInfoDto() {
    }
}
