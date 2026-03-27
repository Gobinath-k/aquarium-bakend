-- Insert Categories
INSERT INTO category (name, slug, emoji, description) VALUES
('Live Fish', 'live-fish', '🐟', 'Healthy hand-picked fresh water fish'),
('Live Plants', 'live-plants', '🌿', 'Aquarium plants for your aquascape'),
('Accessories', 'accessories', '🏠', 'Aquarium tanks and hardware'),
('Medicine', 'medicine', '💊', 'Pet medicines and water conditioners'),
('Food', 'food', '🍖', 'Premium food for fish and other pets'),
('Filters', 'filters', '🔧', 'Internal and external filtration systems'),
('Decor', 'decor', '🎨', 'Aquarium toys and decorations'),
('Birds', 'birds', '🦜', 'Premium birds and bird supplies'),
('Spare Parts', 'spare-parts', '⚙️', 'Replacement parts for aquarium gear');

-- Insert Products (Sample across categories)
-- Category 1: Live Fish
INSERT INTO product (name, price, original_price, emoji, sub_type, is_sale, is_new, is_enquiry_only, category_id) VALUES
('Betta Fish | Single', 150.00, 250.00, '🐡', 'betta', TRUE, FALSE, FALSE, 1),
('Halfmoon Betta | Single', 299.00, NULL, '🐡', 'betta', FALSE, FALSE, FALSE, 1),
('Crown Tail Betta | Single', 450.00, NULL, '🐡', 'betta', FALSE, TRUE, FALSE, 1),
('Fancy Guppy Fish | Pair', 80.00, 120.00, '🐠', 'guppy', TRUE, FALSE, FALSE, 1),
('Moscow Blue Guppy | Pair', 120.00, NULL, '🐠', 'guppy', FALSE, FALSE, FALSE, 1),
('Gold Fish | Single', 120.00, 200.00, '🐟', 'goldfish', TRUE, FALSE, FALSE, 1),
('Arowana Fish | 4–5 inch', 1200.00, NULL, '🦈', 'arowana', FALSE, FALSE, TRUE, 1),
('Oscar Fish | 3–4 inch', 180.00, 280.00, '🐡', 'oscar', TRUE, FALSE, FALSE, 1);

-- Category 3: Accessories
INSERT INTO product (name, price, original_price, emoji, sub_type, is_sale, is_new, is_enquiry_only, category_id) VALUES
('Air Pump — Small', 218.00, 450.00, '🔄', 'air-pump', TRUE, FALSE, FALSE, 3),
('External Canister Filter', 3780.00, NULL, '🔬', 'filters', FALSE, FALSE, FALSE, 3),
('Aquarium LED Light', 699.00, 999.00, '💡', 'lights', TRUE, FALSE, FALSE, 3),
('Aquarium Heater 100W', 499.00, NULL, '🌡️', 'heaters', FALSE, FALSE, FALSE, 3);

-- Category 5: Food
INSERT INTO product (name, price, original_price, emoji, sub_type, is_sale, is_new, is_enquiry_only, category_id) VALUES
('Guppy Flakes 100ml', 125.00, 199.00, '🍖', 'fish-food', TRUE, FALSE, FALSE, 5),
('Tetra Flakes 100ml', 125.00, 199.00, '🌀', 'fish-food', TRUE, FALSE, FALSE, 5),
('Baby Fry Food 45g', 99.00, 145.00, '🫧', 'fish-food', FALSE, FALSE, FALSE, 5);
