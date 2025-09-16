package com.rrhdyh.schedule.dao;
import com.rrhdyh.schedule.util.JDBCUtil;
import java.lang.reflect.Field ;
import java.lang.reflect.InvocationTargetException;
import java.sql.* ;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
public class BaseDao {
    //公共的查询方法返回的是单个对象
    public <T> T baseQueryObject(Class<T> clazz, String sql, Object... args) throws SQLException {
        T t = null;
          Connection connection = JDBCUtil.getConnection();
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        int rows = 0;
        try {
//          准备语句对象
            preparedStatement = connection.prepareStatement(sql);
//          设置语句上的参数
            for (int i = 0; i < args.length; i++) {
                preparedStatement.setObject(i + 1, args[i]);
            }
//执行查询
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                t = (T) resultSet.getObject(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (null != resultSet) {
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (null != preparedStatement) {
                try {
                    preparedStatement.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            JDBCUtil.releaseConnection();
        }
        return t;
    }


    public <T> List<T> baseQuery(Class clazz, String sql, Object... args) throws SQLException {
        List<T> list = new ArrayList<>();
        Connection connection = JDBCUtil.getConnection();
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        int rows = 0;
        try {
//准备语句对象
            preparedStatement = connection.prepareStatement(sql);
            for (int i = 0; i < args.length; i++) {
                preparedStatement.setObject(i + 1, args[i]);
            }
            //执行查询
            resultSet = preparedStatement.executeQuery();
            ResultSetMetaData metaData = resultSet. getMetaData();int columnCount = metaData.getColumnCount();
            while (resultSet. next()){
//使用反射实例化对象
                Object obj =clazz.getDeclaredConstructor().newInstance();
                for (int i=1; i<=columnCount; i++){
                    String columnName = metaData.getColumnLabel(i);
                    Object value = resultSet.getObject(columnName);
                    //处理datetime类型字段和java.util.Data转换问题
                    if(value.getClass().equals(LocalDateTime.class)){
                        value= Timestamp.valueOf((LocalDateTime) value);
                    }
                    Field field = clazz.getDeclaredField(columnName);
                    field.setAccessible(true);
                    field.set(obj , value);
                }
                list.add((T)obj);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (null !=resultSet){
                try {
                    resultSet.close();
                }catch( SQLException e){
                    throw new RuntimeException(e);
                }
            }
                if (null!= preparedStatement) {
                    try {
                        preparedStatement.close();}catch( SQLException e){
                        throw new RuntimeException(e);
                    }
                }
                JDBCUtil.releaseConnection();
            }
                return list;
    }
//    /通用的增删改方法
    public int baseUpdate(String sql, Object...args){
///获取连接
        Connection connection = JDBCUtil.getConnection();
        PreparedStatement preparedStatement=null;
        int rows = 0;
        try {
//准备语句对象
            preparedStatement = connection.prepareStatement( sql);//设置语句上的参数
            for (int i=0; i < args. length; i++){
                preparedStatement.setObject(i+1 , args[i]);
            }
//执行增删改executeUpdate
            rows = preparedStatement.executeUpdate();//释放资源(可选)
        }catch( SQLException e){
            e.printStackTrace();} finally {
            if (null != preparedStatement) {
                try {
                    preparedStatement.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            JDBCUtil.releaseConnection();
        }
        return rows;
    }


    public int baseUpdatepk(String sql, Object... args) {
        Connection connection = JDBCUtil.getConnection();
        PreparedStatement preparedStatement = null;
        int rows = 0;
        ResultSet generatedKeys = null;
        try {
            // 准备语句对象，指定需要返回生成的主键
            preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            // 设置语句上的参数
            for (int i = 0; i < args.length; i++) {
                preparedStatement.setObject(i + 1, args[i]);
            }

            // 执行增删改 executeUpdate
            rows = preparedStatement.executeUpdate();

            // 获取生成的主键（如果有）
            if (rows > 0 && sql.trim().toUpperCase().startsWith("INSERT")) {
                generatedKeys = preparedStatement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    // 返回生成的主键值
                    return generatedKeys.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // 释放资源
            try {
                if (generatedKeys != null) {
                    generatedKeys.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            JDBCUtil.releaseConnection();
        }

        // 对于非插入操作或插入失败的情况，返回受影响的行数
        return rows;
    }
}
