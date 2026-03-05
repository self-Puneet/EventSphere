-- V1__init.sql
-- Initial schema migration for EventSphere
use eventsphere;

CREATE TABLE organizations (
                               id            VARCHAR(255) NOT NULL,
                               name          VARCHAR(255) NOT NULL,
                               slug          VARCHAR(255) NOT NULL,
                               domain        VARCHAR(255),
                               description   TEXT,
                               logo_url      VARCHAR(512),
                               logo_asset_id VARCHAR(255),
                               status        VARCHAR(50)  NOT NULL,
                               settings      JSON,
                               created_at    TIMESTAMP(6) NOT NULL,
                               updated_at    TIMESTAMP(6) NOT NULL,

                               CONSTRAINT pk_organizations PRIMARY KEY (id),
                               CONSTRAINT uq_organizations_slug UNIQUE (slug),
                               CONSTRAINT uq_organizations_domain UNIQUE (domain)
);

CREATE TABLE users (
                       id              VARCHAR(255) NOT NULL,
                       email           VARCHAR(255) NOT NULL,
                       password_hash   VARCHAR(512) NOT NULL,
                       display_name    VARCHAR(255),
                       phone_number    VARCHAR(50),
                       avatar_url      VARCHAR(512),
                       avatar_asset_id VARCHAR(255),
                       is_active       BOOLEAN NOT NULL DEFAULT TRUE,
                       created_at      TIMESTAMP(6) NOT NULL,
                       updated_at      TIMESTAMP(6) NOT NULL,

                       CONSTRAINT pk_users PRIMARY KEY (id),
                       CONSTRAINT uq_users_email UNIQUE (email)
);

CREATE TABLE organization_members (
                                      id              VARCHAR(255) NOT NULL,
                                      organization_id VARCHAR(255) NOT NULL,
                                      user_id         VARCHAR(255) NOT NULL,
                                      status          VARCHAR(50)  NOT NULL,
                                      primary_role    VARCHAR(50)  NOT NULL,
                                      joined_at       TIMESTAMP(6),
                                      created_at      TIMESTAMP(6) NOT NULL,
                                      updated_at      TIMESTAMP(6) NOT NULL,

                                      CONSTRAINT pk_organization_members PRIMARY KEY (id),
                                      CONSTRAINT fk_org_members_org FOREIGN KEY (organization_id) REFERENCES organizations(id),
                                      CONSTRAINT fk_org_members_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE user_roles (
                            id                     VARCHAR(255) NOT NULL,
                            organization_member_id VARCHAR(255) NOT NULL,
                            role_name              VARCHAR(50)  NOT NULL,
                            status                 VARCHAR(50)  NOT NULL,
                            assigned_by_member_id  VARCHAR(255),
                            action_by_member_id    VARCHAR(255),
                            assigned_at            TIMESTAMP(6),
                            action_at              TIMESTAMP(6) NOT NULL,

                            CONSTRAINT pk_user_roles PRIMARY KEY (id),
                            CONSTRAINT fk_user_roles_member FOREIGN KEY (organization_member_id) REFERENCES organization_members(id),
                            CONSTRAINT fk_user_roles_assigned_by FOREIGN KEY (assigned_by_member_id) REFERENCES organization_members(id),
                            CONSTRAINT fk_user_roles_action_by FOREIGN KEY (action_by_member_id) REFERENCES organization_members(id)
);

CREATE TABLE user_permissions (
                                  id                     VARCHAR(255) NOT NULL,
                                  organization_member_id VARCHAR(255) NOT NULL,
                                  permission             VARCHAR(100) NOT NULL,
                                  source                 VARCHAR(50)  NOT NULL,
                                  permission_status      VARCHAR(50)  NOT NULL,
                                  assigned_by_member_id  VARCHAR(255),
                                  action_by_member_id    VARCHAR(255),
                                  assigned_at            TIMESTAMP(6),
                                  action_at              TIMESTAMP(6) NOT NULL,

                                  CONSTRAINT pk_user_permissions PRIMARY KEY (id),
                                  CONSTRAINT fk_user_permissions_member FOREIGN KEY (organization_member_id) REFERENCES organization_members(id),
                                  CONSTRAINT fk_user_permissions_assigned_by FOREIGN KEY (assigned_by_member_id) REFERENCES organization_members(id),
                                  CONSTRAINT fk_user_permissions_action_by FOREIGN KEY (action_by_member_id) REFERENCES organization_members(id)
);

CREATE TABLE assets (
                        id              VARCHAR(255) NOT NULL,
                        file_name       VARCHAR(255) NOT NULL,
                        file_path       VARCHAR(512) NOT NULL,
                        status          VARCHAR(50)  NOT NULL,
                        uploaded_by     VARCHAR(255) NOT NULL,
                        organization_id VARCHAR(255) NOT NULL,
                        entity_type     VARCHAR(100),
                        entity_id       VARCHAR(255),
                        created_at      TIMESTAMP(6) NOT NULL,
                        updated_at      TIMESTAMP(6) NOT NULL,

                        CONSTRAINT pk_assets PRIMARY KEY (id),
                        CONSTRAINT fk_assets_uploaded_by FOREIGN KEY (uploaded_by) REFERENCES users(id),
                        CONSTRAINT fk_assets_organization FOREIGN KEY (organization_id) REFERENCES organizations(id)
);

ALTER TABLE organizations
    ADD CONSTRAINT fk_org_logo_asset
        FOREIGN KEY (logo_asset_id) REFERENCES assets(id);

ALTER TABLE users
    ADD CONSTRAINT fk_user_avatar_asset
        FOREIGN KEY (avatar_asset_id) REFERENCES assets(id);

CREATE INDEX idx_org_members_org ON organization_members(organization_id);
CREATE INDEX idx_org_members_user ON organization_members(user_id);
CREATE INDEX idx_user_roles_member ON user_roles(organization_member_id);
CREATE INDEX idx_user_permissions_member ON user_permissions(organization_member_id);
CREATE INDEX idx_assets_org ON assets(organization_id);
CREATE INDEX idx_assets_uploaded_by ON assets(uploaded_by);
CREATE INDEX idx_assets_entity ON assets(entity_type, entity_id);