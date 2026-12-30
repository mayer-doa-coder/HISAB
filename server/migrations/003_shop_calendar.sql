-- The shop identity and ownership relation arrive with enrollment (03.04).
CREATE TABLE hisab.shop_settings (
    shop_id text PRIMARY KEY CHECK (btrim(shop_id) <> ''),
    currency text NOT NULL DEFAULT 'BDT' CHECK (currency = 'BDT'),
    timezone text NOT NULL CHECK (btrim(timezone) <> ''),
    business_day_start time NOT NULL DEFAULT '00:00',
    amount_warning_poisha bigint NOT NULL DEFAULT 10000000 CHECK (amount_warning_poisha > 0),
    quantity_warning_scaled bigint NOT NULL DEFAULT 1000000 CHECK (quantity_warning_scaled > 0),
    CHECK (business_day_start < time '24:00' AND extract(second FROM business_day_start) = 0)
);

-- The initial start stays in shop_settings. Append later boundaries by local date.
CREATE TABLE hisab.shop_day_changes (
    shop_id text NOT NULL REFERENCES hisab.shop_settings(shop_id),
    effective_date date NOT NULL CHECK (isfinite(effective_date)),
    business_day_start time NOT NULL,
    PRIMARY KEY (shop_id, effective_date),
    CHECK (business_day_start < time '24:00' AND extract(second FROM business_day_start) = 0)
);
