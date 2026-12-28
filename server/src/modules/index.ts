import auth from "./auth/index.ts";
import baki from "./baki/index.ts";
import cashbook from "./cashbook/index.ts";
import customers from "./customers/index.ts";
import inventory from "./inventory/index.ts";
import products from "./products/index.ts";
import sales from "./sales/index.ts";
import shops from "./shops/index.ts";
import sync from "./sync/index.ts";

export const modules = {
  auth,
  shops,
  products,
  customers,
  sales,
  inventory,
  baki,
  cashbook,
  sync,
};
