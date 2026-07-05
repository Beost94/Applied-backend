CREATE TABLE public.job_ad (
                               id bigint NOT NULL,
                               url text NOT NULL,
                               title text,
                               company_name text,
                               description text,
                               positions text,
                               created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP NOT NULL,
                               due_date text,
                               is_active boolean DEFAULT true NOT NULL
);

CREATE SEQUENCE public.job_ad_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

ALTER SEQUENCE public.job_ad_id_seq OWNED BY public.job_ad.id;

ALTER TABLE ONLY public.job_ad
ALTER COLUMN id SET DEFAULT nextval('public.job_ad_id_seq'::regclass);

ALTER TABLE ONLY public.job_ad
    ADD CONSTRAINT job_ad_pkey PRIMARY KEY (id);

ALTER TABLE ONLY public.job_ad
    ADD CONSTRAINT job_ad_url_unique UNIQUE (url);


CREATE TABLE public.contact_person (
                                       contact_id bigint NOT NULL,
                                       job_ad_id bigint NOT NULL,
                                       name text NOT NULL
);

CREATE SEQUENCE public.contact_person_contact_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

ALTER SEQUENCE public.contact_person_contact_id_seq OWNED BY public.contact_person.contact_id;

ALTER TABLE ONLY public.contact_person
ALTER COLUMN contact_id SET DEFAULT nextval('public.contact_person_contact_id_seq'::regclass);

ALTER TABLE ONLY public.contact_person
    ADD CONSTRAINT contact_person_pkey PRIMARY KEY (contact_id);

ALTER TABLE ONLY public.contact_person
    ADD CONSTRAINT contact_person_job_ad_id_fkey
    FOREIGN KEY (job_ad_id) REFERENCES public.job_ad(id) ON DELETE CASCADE;


CREATE TABLE public.phone_number (
                                     phone_id bigint NOT NULL,
                                     job_ad_id bigint NOT NULL,
                                     phone_number text NOT NULL
);

CREATE SEQUENCE public.phone_number_phone_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

ALTER SEQUENCE public.phone_number_phone_id_seq OWNED BY public.phone_number.phone_id;

ALTER TABLE ONLY public.phone_number
ALTER COLUMN phone_id SET DEFAULT nextval('public.phone_number_phone_id_seq'::regclass);

ALTER TABLE ONLY public.phone_number
    ADD CONSTRAINT phone_number_pkey PRIMARY KEY (phone_id);

ALTER TABLE ONLY public.phone_number
    ADD CONSTRAINT phone_number_job_ad_id_fkey
    FOREIGN KEY (job_ad_id) REFERENCES public.job_ad(id) ON DELETE CASCADE;


CREATE TABLE public.email (
                              email_id bigint NOT NULL,
                              job_ad_id bigint NOT NULL,
                              email text NOT NULL
);

CREATE SEQUENCE public.email_email_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

ALTER SEQUENCE public.email_email_id_seq OWNED BY public.email.email_id;

ALTER TABLE ONLY public.email
ALTER COLUMN email_id SET DEFAULT nextval('public.email_email_id_seq'::regclass);

ALTER TABLE ONLY public.email
    ADD CONSTRAINT email_pkey PRIMARY KEY (email_id);

ALTER TABLE ONLY public.email
    ADD CONSTRAINT email_job_ad_id_fkey
    FOREIGN KEY (job_ad_id) REFERENCES public.job_ad(id) ON DELETE CASCADE;


CREATE TABLE public.qualification_requirement (
                                                  id bigint NOT NULL,
                                                  job_ad_id bigint NOT NULL,
                                                  requirement text NOT NULL
);

CREATE SEQUENCE public.qualification_requirement_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

ALTER SEQUENCE public.qualification_requirement_id_seq OWNED BY public.qualification_requirement.id;

ALTER TABLE ONLY public.qualification_requirement
ALTER COLUMN id SET DEFAULT nextval('public.qualification_requirement_id_seq'::regclass);

ALTER TABLE ONLY public.qualification_requirement
    ADD CONSTRAINT qualification_requirement_pkey PRIMARY KEY (id);

ALTER TABLE ONLY public.qualification_requirement
    ADD CONSTRAINT qualification_requirement_job_ad_id_fkey
    FOREIGN KEY (job_ad_id) REFERENCES public.job_ad(id) ON DELETE CASCADE;


CREATE TABLE public.skill (
                              id bigint NOT NULL,
                              job_ad_id bigint NOT NULL,
                              skill text NOT NULL
);

CREATE SEQUENCE public.skill_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

ALTER SEQUENCE public.skill_id_seq OWNED BY public.skill.id;

ALTER TABLE ONLY public.skill
ALTER COLUMN id SET DEFAULT nextval('public.skill_id_seq'::regclass);

ALTER TABLE ONLY public.skill
    ADD CONSTRAINT skill_pkey PRIMARY KEY (id);

ALTER TABLE ONLY public.skill
    ADD CONSTRAINT skill_job_ad_id_fkey
    FOREIGN KEY (job_ad_id) REFERENCES public.job_ad(id) ON DELETE CASCADE;


CREATE TABLE public.key_theme (
                                  id bigint NOT NULL,
                                  job_ad_id bigint NOT NULL,
                                  key_theme text NOT NULL
);

CREATE SEQUENCE public.key_theme_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

ALTER SEQUENCE public.key_theme_id_seq OWNED BY public.key_theme.id;

ALTER TABLE ONLY public.key_theme
ALTER COLUMN id SET DEFAULT nextval('public.key_theme_id_seq'::regclass);

ALTER TABLE ONLY public.key_theme
    ADD CONSTRAINT key_theme_pkey PRIMARY KEY (id);

ALTER TABLE ONLY public.key_theme
    ADD CONSTRAINT key_theme_job_ad_id_fkey
    FOREIGN KEY (job_ad_id) REFERENCES public.job_ad(id) ON DELETE CASCADE;


CREATE TABLE public.app_user (
                                 id uuid NOT NULL,
                                 email character varying(255) NOT NULL,
                                 password_hash character varying(255) NOT NULL,
                                 role character varying(50) DEFAULT 'USER'::character varying NOT NULL,
                                 created_at timestamp without time zone DEFAULT now() NOT NULL
);

ALTER TABLE ONLY public.app_user
    ADD CONSTRAINT app_user_pkey PRIMARY KEY (id);

ALTER TABLE ONLY public.app_user
    ADD CONSTRAINT app_user_email_key UNIQUE (email);


CREATE TABLE public.refresh_token (
                                      id uuid NOT NULL,
                                      user_id uuid NOT NULL,
                                      token_hash character varying(255) NOT NULL,
                                      expires_at timestamp without time zone NOT NULL,
                                      revoked_at timestamp without time zone,
                                      created_at timestamp without time zone DEFAULT now() NOT NULL
);

ALTER TABLE ONLY public.refresh_token
    ADD CONSTRAINT refresh_token_pkey PRIMARY KEY (id);

ALTER TABLE ONLY public.refresh_token
    ADD CONSTRAINT refresh_token_token_hash_key UNIQUE (token_hash);

ALTER TABLE ONLY public.refresh_token
    ADD CONSTRAINT refresh_token_user_id_fkey
    FOREIGN KEY (user_id) REFERENCES public.app_user(id) ON DELETE CASCADE;

CREATE INDEX idx_refresh_token_user_id
    ON public.refresh_token USING btree (user_id);

CREATE INDEX idx_refresh_token_expires_at
    ON public.refresh_token USING btree (expires_at);