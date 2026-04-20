DROP FUNCTION IF EXISTS restaurant.refresh_order_restaurant_m_view();

CREATE OR REPLACE FUNCTION restaurant.refresh_order_restaurant_m_view()
RETURNS trigger
LANGUAGE plpgsql
AS '
BEGIN
    REFRESH MATERIALIZED VIEW restaurant.order_restaurant_m_view;
    RETURN NULL;
END;
';

DROP TRIGGER IF EXISTS refresh_order_restaurant_m_view ON restaurant.restaurant_products;

CREATE TRIGGER refresh_order_restaurant_m_view
    AFTER INSERT OR UPDATE OR DELETE OR TRUNCATE
                    ON restaurant.restaurant_products
                        FOR EACH STATEMENT
                        EXECUTE PROCEDURE restaurant.refresh_order_restaurant_m_view();