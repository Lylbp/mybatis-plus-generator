package com.lylbp.generator.config;


import com.baomidou.mybatisplus.annotation.IdType;

public class Config {
    /**
     * 作者
     */
    public static final String AUTHOR = "weiwenbin";

    /////////////////////////////////////////////路径相关///////////////////////////////////////////////////////////
    /**
     * controller,service,mapper,serviceImpl输出路径
     */
    public static final String OUT_OUT_DIR = "E:\\code\\java\\lylbp\\Hatzi-Cloud\\hatzi-iam\\src\\main\\java\\";

    /**
     * xml文件输出路径
     */
    public static final String XML_PATH = "E:\\code\\java\\lylbp\\Hatzi-Cloud\\hatzi-iam\\src\\main\\resources\\mapper";

    /**
     * dto输出路径
     */
    public static final String DTO_PATH = "E:\\code\\java\\lylbp\\Hatzi-Cloud\\hatzi-iam-api\\src\\main\\java\\com\\hatzi\\iam\\api\\dto\\tenant\\orgtype";

    /**
     * form输出路径
     */
    public static final String FORM_PATH = "E:\\code\\java\\lylbp\\Hatzi-Cloud\\hatzi-iam-api\\src\\main\\java\\com\\hatzi\\iam\\api\\form\\tenant\\orgtype";

    /**
     * vo输出路径
     */
    public static final String VO_PATH = "E:\\code\\java\\lylbp\\Hatzi-Cloud\\hatzi-iam-api\\src\\main\\java\\com\\hatzi\\iam\\api\\vo\\tenant\\orgtype";

    /**
     * convert输出路径
     */
    public static final String CONVERT_PATH = "E:\\code\\java\\lylbp\\Hatzi-Cloud\\hatzi-iam-api\\src\\main\\java\\com\\hatzi\\iam\\api\\convert";

    /////////////////////////////////////////////包名相关///////////////////////////////////////////////////////////
    public static final String BASE_PACK = "com.hatzi";
    public static final String BASE_CORE_UTIL_PACK = "com.hatzi.core.util.*";
    public static final String BASE_CORE_ENTITY_PACK = "com.hatzi.core.entity.*";
    public static final String MYBATIS_UTIL_PACK = "com.hatzi.mybatis.util.MybatisUtil";

    /**
     * controller包名
     */
    public static final String PACKAGE_NAME_CONTROLLER = "com.hatzi.iam.controller.op";

    /**
     * 包名：entity
     */
    public static final String PACKAGE_NAME_ENTITY = "com.hatzi.iam.api.entity";


    /**
     * 包名：mapper
     */
    public static final String PACKAGE_NAME_MAPPER = "com.hatzi.iam.mapper";

    /**
     * 包名：service
     */
    public static final String PACKAGE_NAME_SERVICE = "com.hatzi.iam.service";

    /**
     * 包名：service.impl
     */
    public static final String PACKAGE_NAME_SERVICE_IMPL = "com.hatzi.iam.service.impl";

    /**
     * 包名：dto
     */
    public static final String PACKAGE_NAME_DTO = "com.hatzi.iam.api.dto.tenant.orgtype";

    /**
     * 包名：form
     */

    public static final String PACKAGE_NAME_FORM = "com.hatzi.iam.api.form.tenant.orgtype";

    /**
     * 包名：vo
     */
    public static final String PACKAGE_NAME_VO = "com.hatzi.iam.api.vo.tenant.orgtype";

    /**
     * 包名：convert
     */
    public static final String PACKAGE_NAME_CONVERT = "com.hatzi.iam.api.convert";

    /////////////////////////////////////////////模版文件配置///////////////////////////////////////////////////////////
    /**
     * controller模版地址
     */
    public static final String CONTROLLER_TEMPLATE = "/templates/lylbp3.x/myController.java.vm";


    /**
     * service模版地址
     */
    public static final String SERVICE_TEMPLATE = "/templates/lylbp3.x/myService.java.vm";

    /**
     * serviceImpl模版地址
     */
    public static final String SERVICE_IMPL_TEMPLATE = "/templates/lylbp3.x/myServiceImpl.java.vm";

    /**
     * mapper模版地址
     */
    public static final String MAPPER_TEMPLATE = "/templates/lylbp3.x/myMapper.java.vm";


    /**
     * xml模版地址
     */
    public static final String XML_TEMPLATE = "/templates/lylbp3.x/myMapper.xml.vm";

    /**
     * entity模版地址
     */
    public static final String ENTITY_TEMPLATE = "/templates/lylbp3.x/entity.java.vm";

    /**
     * VO模版地址
     */
    public static final String VO_TEMPLATE = "/templates/lylbp3.x/entity.vo.java.vm";


    /**
     * DTO查询模版地址
     */
    public static final String DTO_QUERY_TEMPLATE = "/templates/lylbp3.x/entity.dtoQuery.java.vm";

    /**
     * DTO新增模版地址
     */
    public static final String DTO_CREATE_TEMPLATE = "/templates/lylbp3.x/entity.dtoCreate.java.vm";

    /**
     * DTO新增模版地址
     */
    public static final String DTO_UPDATE_TEMPLATE = "/templates/lylbp3.x/entity.dtoUpdate.java.vm";


    /**
     * DTO模版地址
     */
    public static final String DTO_TEMPLATE = "/templates/lylbp3.x/entity.dto.java.vm";

    /**
     * Form查询模版地址
     */
    public static final String FORM_QUERY_TEMPLATE = "/templates/lylbp3.x/entity.formQuery.java.vm";

    /**
     * Form新增模版地址
     */
    public static final String FORM_CREATE_TEMPLATE = "";


    /**
     * Form编辑模版地址
     */
    public static final String FORM_UPDATE_TEMPLATE = "";

    /**
     * convertMapper模版地址
     */
    public static final String CONVERT_MAPPER_TEMPLATE = "/templates/lylbp3.x/entity.convertMapper.java.vm";
    /////////////////////////////////////////////其他配置///////////////////////////////////////////////////////////
    /**
     * controller公共父类[空串无效]
     */
    public static final String SUPER_CONTROLLER_CLASS = "";

    /**
     * 逻辑删除字段[空串无效]
     */
    public static final String FIELD_LOGIC_DELETE_NAME = "is_del";

    /**
     * 逻辑删除字段默认值
     */
    public static final String FIELD_LOGIC_DELETE_DEFAULT_VALUE = "false";

    /**
     * 添加自动填充[空串无效]
     */
    public static final String CREATE_FILL = "created_time,created_by,is_del,app_id,tenant_id";

    /**
     * 编辑自动填充[空串无效]
     */
    public static final String UPDATE_FILL = "updated_by,updated_time,del_time_str";

    /**
     * 是否支持Swagger
     */
    public static final Boolean SWAGGER_SUPPORT = true;


    /**
     * entity是否支持lombok
     */
    public static final Boolean ENTITY_LOMBOK_SUPPORT = true;

    /**
     * entity属性上添加表字段映射
     */
    public static final Boolean ENTITY_TABLE_FIELD_ANNOTATION_ENABLE = true;

    /**
     * entity是否生成序列化id
     */
    public static final Boolean ENTITY_SERIAL_VERSION_UID = true;

    /**
     * Boolean 类型字段是否移除 is 前缀（默认 false）
     */
    public static final Boolean ENTITY_BOOLEAN_COLUMN_REMOVE_IS_PREFIX = false;

    /**
     * entity主键类型
     */
    public static final IdType ENTITY_ID_TYPE = IdType.ASSIGN_ID;

    /**
     * VO中不生成的字段[空串无效]
     */
    public static final String VO_NOT_RETURN_FIELD = "is_del,created_by,updated_by,del_time_str";
}
