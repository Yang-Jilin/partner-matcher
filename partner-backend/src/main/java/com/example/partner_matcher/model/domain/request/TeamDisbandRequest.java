package com.example.partner_matcher.model.domain.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class TeamDisbandRequest implements Serializable {

    private static final long serialVersionUID = 1693115161439437213L;

    /**
     * 队伍id
     */
    private Long teamId;

}
