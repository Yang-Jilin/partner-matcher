package com.example.partner_matcher.model.domain.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class TeamQuitRequest implements Serializable {

    private static final long serialVersionUID = 1741888465613275240L;

    /**
     * 队伍id
     */
    private Long teamId;

}
