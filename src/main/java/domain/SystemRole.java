package domain;

import routers.RouteNames;

public enum SystemRole {
    ADMINISTRATOR(RouteNames.values()),
    MANAGER(new RouteNames[]{RouteNames.VIEW_SKILLS, RouteNames.VIEW_STAFF, RouteNames.ADD_SKILL,
            RouteNames.ADD_STAFF}),
    STAFF_USER(new RouteNames[]{RouteNames.VIEW_USER_SKILLS, RouteNames.EDIT_USER_DETAILS});

    public final RouteNames[] navRoutes;

    SystemRole(RouteNames[] navRoutes) {
        this.navRoutes = navRoutes;
    }

    public SystemRole[] getPermittedRoleAssignment() {
        switch (this) {
            case ADMINISTRATOR:
                return new SystemRole[]{ADMINISTRATOR, MANAGER, STAFF_USER};
            case MANAGER:
                return new SystemRole[]{MANAGER, STAFF_USER};
            case STAFF_USER:
            default:
                return new SystemRole[]{STAFF_USER};
        }
    }
}
