package fr.foodlyshare.foodlyshare.dto.user;

import fr.foodlyshare.foodlyshare.constant.StatusEnum;

public record UpdateUserStatusDTO(

    StatusEnum status
) {}
