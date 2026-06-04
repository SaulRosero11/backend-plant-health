INSERT INTO crop_catalog (crop_key, display_name_es, display_name_en, harvest_cycle_days) VALUES
    ('apple',       'Manzana',         'Apple',        180),
    ('blueberry',   'Arándano',        'Blueberry',    90),
    ('cherry',      'Cereza',          'Cherry',       120),
    ('corn',        'Maíz',            'Corn',         100),
    ('grape',       'Uva',             'Grape',        150),
    ('orange',      'Naranja',         'Orange',       200),
    ('peach',       'Melocotón',       'Peach',        130),
    ('bell_pepper', 'Pimiento morrón', 'Bell Pepper',  90),
    ('potato',      'Papa',            'Potato',       100),
    ('squash',      'Calabaza',        'Squash',       85),
    ('strawberry',  'Fresa',           'Strawberry',   60),
    ('soybean',     'Soja',            'Soybean',      120),
    ('tomato',      'Tomate',          'Tomato',       80)
ON CONFLICT (crop_key) DO NOTHING;
