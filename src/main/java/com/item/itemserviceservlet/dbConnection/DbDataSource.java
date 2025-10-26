package com.item.itemserviceservlet.dbConnection;

import javax.annotation.Resource;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;


public class DbDataSource {
    @Resource
   private static DataSource dataSource = null;

   private DbDataSource() {}

   public  static DataSource getDataSource() {
       if (dataSource == null) {
           Context initCtx = null;
           try {
               initCtx = new InitialContext();
               Context envCtx = (Context) initCtx.lookup("java:comp/env");
               dataSource = (DataSource) envCtx.lookup("jdbc/item");
           } catch (NamingException e) {
               throw new RuntimeException(e);
           }
       }
       return dataSource;
   }
}
