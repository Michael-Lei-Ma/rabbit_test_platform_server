package com.rabbit.keyword;

import com.rabbit.model.Result;
import com.rabbit.model.TTestDatabese;
import com.rabbit.utils.DbUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;
import java.util.Map;

public class BaseKeyWords {

    //    数据库操作
    public static Result runSQL(TTestDatabese testDatabese, String data, Map vars) throws Exception {
        Connection connection = DbUtil.createConnection(testDatabese.getConnectUrl(),
                testDatabese.getUsername(), testDatabese.getPassword().trim(), testDatabese.getType());
        Statement statement = connection.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
        try {
            boolean execute = statement.execute(data);
            if (execute) {
                return Result.success("执行Sql成功！");
            } else {
                int exeCount = statement.getUpdateCount();
                return Result.success("执行Sql成功,操作数据库" + exeCount + "条");
            }
        } catch (Exception e) {
            return Result.fail("执行Sql失败！{}" ,e.getMessage());
        } finally {
            if (statement != null) {
                statement.close();
            }
            if (connection != null) {
                connection.close();
            }
        }
    }

    public static Result runQuerySQL(TTestDatabese testDatabese, String data, Map vars) throws Exception {
        Connection connection = DbUtil.createConnection(testDatabese.getConnectUrl(),
                testDatabese.getUsername(), testDatabese.getPassword().trim(), testDatabese.getType());
        List<Map<String, String>> maps = DbUtil.executeQuery(connection, data);
        if (connection != null) {
            connection.close();
        }
        if (maps.size() >= 1) {
            vars.putAll(maps.get(0));
        }
        return Result.success("执行Sql成功！");
    }

    public static Result runUpdateSQL(TTestDatabese testDatabese, String data, Map vars) throws Exception {
        Connection connection = DbUtil.createConnection(testDatabese.getConnectUrl(),
                testDatabese.getUsername(), testDatabese.getPassword().trim(), testDatabese.getType());
        Integer integer = DbUtil.executeUpdate(connection, data);
        if (connection != null) {
            connection.close();
        }
        return Result.success("执行Sql成功！影响[{}]条", String.valueOf(integer));
    }


}
