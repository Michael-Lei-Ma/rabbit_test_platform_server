package com.rabbit.service.Impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.rabbit.model.TApi;
import com.rabbit.model.TApiSuite;
import com.rabbit.model.po.Header;
import com.rabbit.model.po.Query;
import com.rabbit.model.swagger.SwaggerModelAttr;
import com.rabbit.service.ProjectService;
import com.rabbit.service.SwaggerImportService;
import com.rabbit.service.TApiService;
import com.rabbit.service.TApiSuiteService;
import com.rabbit.utils.SwaggerJsonUtils;
import com.rabbit.utils.UserUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;


@Service
public class SwaggerImportServiceImpl implements SwaggerImportService {

    @Resource
    private ProjectService projectService;

    @Resource
    private TApiSuiteService tApiSuiteService;

    @Resource
    private TApiService tApiService;


    /**
     * array
     */
    private static final String ARRAY_VAL = "array";
    /**
     * $ref
     */
    private static final String REF_VAL = "$ref";
    /**
     * format
     */
    private static final String FORMAT_VAL = "format";
    /**
     * schema
     */
    private static final String SCHEMA_VAL = "schema";
    /**
     * 成功的code
     */
    private static final int SUCCESS_CODE = 200;
    /**
     * 递归次数
     */
    private static final int RECURSION_NUMS = 199;


//    @Transactional
//    @Override
//    public void importHtml(String url,Long projectId) {
//        //导入接口，获取json，转成swagger对象
//        //获取所有分类tags，新增到表中
//        //获取basePath host
//        //获取接口地址，请求方法，新增至表中
//        //查询项目是否存在
//        Project project = projectService.selectByPrimaryKey(projectId);
//        HttpUtils request = new HttpUtils();
//        request.setDefaultContentEncoding("utf-8");
////        HttpResp hr;
////        try {
////            hr = request.sendGet(url);
////        } catch (IOException e) {
////            throw new IllegalArgumentException("url解析失败，请调整后重试");
////        }
//        JSONObject jsonObject = JSONObject.parseObject(url);
//        Swagger swagger = JSONObject.toJavaObject(jsonObject, Swagger.class);
//        //所有分类   记得判断重复
//        List<Tag> tags = swagger.getTags();
//        if (tags!=null){
//            List<TApiSuite> tApiSuites = tags.stream().map(o->{
//                TApiSuite tApiSuite = new TApiSuite();
//                tApiSuite.setName(o.getName());
//                tApiSuite.setProjectId(projectId);
//                tApiSuite.setRemark(o.getDescription());
//                tApiSuite.setCreateBy(UserUtil.getLoginUser().getUsername());
//                tApiSuite.setUpdateBy(UserUtil.getLoginUser().getUsername());
//                return tApiSuite;
//            }).collect(Collectors.toList());
//            //新增分类
//            tApiSuiteService.batchInsert(tApiSuites,projectId);
//        }
//
//        //所有接口
//        Map<String,Path> paths = swagger.getPaths();
//        if (paths == null){
//            throw new IllegalArgumentException("没有检测到接口信息");
//        }
//        paths.keySet().forEach(o->{
//            ApiEditForm apiEditForm = new ApiEditForm();
//            Path pathVo = swagger.getPath(o);
//            Map<HttpMethod, Operation> methodOperationMap = pathVo.getOperationMap();
//            methodOperationMap.keySet().forEach(m->{
//                Operation operation = methodOperationMap.get(m);
//                //弃用的接口不导入
//                if (operation.isDeprecated() != null && operation.isDeprecated()){
//                    return;
//                }
//                apiEditForm.setName(operation.getSummary());
//                apiEditForm.setMethod(m.name());
//                apiEditForm.setProjectId(projectId);
//                List<TApiSuite> tApiSuiteList = tApiSuiteService.findByNameAndProjectId(operation.getTags().get(0),projectId);
//                apiEditForm.setApiSuiteId(tApiSuiteList.get(0).getId());
//                apiEditForm.setEnvId(-1L);
//
//                //协议+域名
//                apiEditForm.setDomain("http://"+swagger.getHost()+swagger.getBasePath());
//                List<Parameter> parameters = operation.getParameters();//参数列表
//                //请求头
//                List<Header> headers = parameters.stream().filter(parameter -> parameter.getIn().
//                        equals(ParameterIn.HEADER.getValue())).map(pa->{
//                    Header header = new Header();
////                  bodyData.setType(parameter.getType);
//                    header.setKey(pa.getName());
//                    header.setRemark(pa.getDescription());
//                    return header;
//                }).collect(Collectors.toList());
//
//                //请求体
//                List<BodyData> bodys = parameters.stream().filter(parameter -> parameter.getIn().
//                        equals(ParameterIn.BODY.getValue())).map(pa->{
//                    BodyData bodyData = new BodyData();
//                    Map<String,Object> map = pa.getVendorExtensions();
//                    map.get(pa.getName());
//                    bodyData.setKey(pa.getName());
//                    bodyData.setRemark(pa.getDescription());
//                    return bodyData;
//                }).collect(Collectors.toList());
//
//                //请求参数
//                List<Query> querys = parameters.stream().filter(parameter -> parameter.getIn().equals(ParameterIn.QUERY.getValue())).map(pa->{
//                    Query query = new Query();
////                    query.setType(pa.getType);
//                    query.setKey(pa.getName());
//                    return query;
//                }).collect(Collectors.toList());
//                StringBuffer param = new StringBuffer();
//                if (querys.size()>0){
//                    param.append("?");
//                    querys.forEach(q->{
//                        param.append(q.getKey()).append("=").append(q.getKey()).append("&");
//                    });
//                }
//                String paramUrl = StringUtils.isNotBlank(param)?param.substring(0,param.length()-1): String.valueOf(param);
//                apiEditForm.setPath(o+paramUrl);
//                //请求参数 行内
//                List<Query> pathParamList = parameters.stream().filter(parameter -> parameter.getIn().
//                        equals(ParameterIn.PATH.getValue())).map(pa->{
//                    Query query = new Query();
//                    query.setKey(pa.getName());
//                    query.setValue(pa.getName());
//                    return query;
//                }).collect(Collectors.toList());
//                apiEditForm.setReqHeader(headers);
//                apiEditForm.setReqBodyData(bodys);
//                querys.addAll(pathParamList);
//                apiEditForm.setReqQuery(querys);
//                apiEditForm.setCreateBy(UserUtil.getLoginUser().getUsername());
//                apiEditForm.setUpdateBy(UserUtil.getLoginUser().getUsername());
//                tApiService.insertSelective(apiEditForm);
//            });
//        });
//    }

    /**
     * 通过JSON或URL导入服务
     *
     * @param jsonUrl
     * @return net.evecom.scplatform.common.entry.CommonResp<java.lang.String>
     * @author Torres Liu
     * @description //TODO 通过JSON或URL导入服务
     * @date 2020/4/24 5:46 下午
     **/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void swaggerJsonImport(String jsonUrl,Long projectId) throws IOException {
        String jsonStr = jsonUrl;
        CloseableHttpClient httpClient = HttpClientBuilder.create().build();
        //判断是通过url or json传入数据
        if (!StringUtils.isBlank(jsonUrl)) {
            //判断url的有效性
            boolean urlValidity = ifUrlValidity(jsonUrl);
            //判断url是否是swagger的url
            boolean swaggerUrl = ifSwaggerUrl(jsonUrl);
            if (urlValidity && swaggerUrl) {
                HttpGet httpGet = new HttpGet(jsonUrl);
                CloseableHttpResponse response = httpClient.execute(httpGet);
                if (response.getStatusLine().getStatusCode() == SUCCESS_CODE) {
                    HttpEntity entity = response.getEntity();
                    String string = EntityUtils.toString(entity, "utf-8");
                    jsonStr = string;
                }
                response.close();
                httpClient.close();
            } else {
                throw new IllegalArgumentException("传入的url不正确");
            }
        } else {
            throw new IllegalArgumentException("服务导入URL或JSON出错");
        }
       parseJsonStr(jsonStr,projectId);
    }

    /**
     * 解析swaggerJsonStr
     * @param jsonStr
     * @param projectId
     * @throws IOException
     */
    private void parseJsonStr(String jsonStr,Long projectId) throws IOException {
        //转换 JSON string to Map
        Map<String, Object> map = SwaggerJsonUtils.readValue(jsonStr, HashMap.class);
        //解析info
        Map<String, Object> infoMap = (Map<String, Object>) map.get("info");
        //拿到所有二级标题（类标题）的List
        List<Map<String, String>> tags = (List<Map<String, String>>) map.get("tags");
        if (tags!=null){
            List<TApiSuite> tApiSuites = tags.stream().map(o->{
                TApiSuite tApiSuite = new TApiSuite();
                tApiSuite.setName(o.get("name"));
                tApiSuite.setProjectId(projectId);
                tApiSuite.setRemark(o.get("description"));
                tApiSuite.setCreateBy(UserUtil.getLoginUser().getUsername());
                tApiSuite.setUpdateBy(UserUtil.getLoginUser().getUsername());
                return tApiSuite;
            }).collect(Collectors.toList());
            //新增分类
            tApiSuiteService.batchInsert(tApiSuites,projectId);
        }
        //解析model
        Map<String, SwaggerModelAttr> definitinMapOld = parseDefinitions(map);
        Map<String, Map<String, Object>> definitinMap = newParseDefinitions(map);
        //获取服务版本（取得是一级info的版本号）
        String version = (String) infoMap.get("version");
        //解析paths
        Map<String, Map<String, Object>> paths = (Map<String, Map<String, Object>>) map.get("paths");
        //解析bashPath
        String basePath = (String) map.get("basePath");
        String host = "localhost";
        if (basePath != null && !"".equals(basePath)) {
            String[] arr = basePath.split(",");
            if (arr.length > 0 && !"/".equals(arr[0])){
                basePath = arr[0];
            }
        }
        if (paths != null) {
            //通过entrySet()取出映射关系,iterator()迭代，存放到迭代器中
            Iterator<Map.Entry<String, Map<String, Object>>> it = paths.entrySet().iterator();
            //开始遍历paths
            while (it.hasNext()) {
                //拿到单个path的数据信息，用map的Entry对象存起来
                Map.Entry<String, Map<String, Object>> path = it.next();
                Iterator<Map.Entry<String, Object>> it2 = path.getValue().entrySet().iterator();
                //请求url
                String requestUrl = "http://" +host;
                while (it2.hasNext()) {
                    Map.Entry<String, Object> it2Request = it2.next();
                    //请求方法 GET / POST 等等
                    String requestMethod = it2Request.getKey().toUpperCase();
                    //拿到某个接口（服务）的具体数据
                    Map<String, Object> content = (Map<String, Object>) it2Request.getValue();
                    //查询当前库中是否存在operationId和服务名称，如果存在 后续所有数据不会进行添加
                    List<TApi> listByOperationId = tApiService.findByOperationIdAndName(String.valueOf(content.get("operationId")), String.valueOf(content.get("summary")),projectId);
                    if (listByOperationId.size() == 0) {
                        TApi tApi = new TApi();
                        tApi.setProjectId(projectId);
                        TApi addTapi = buildTapiRequestAndResp(tApi,it2,content,requestUrl,basePath,path.getKey(),requestMethod,definitinMap,version,definitinMapOld);
                        //3.添加数据到tapi表
                        addTapi.setCreateBy(UserUtil.getLoginUser().getUsername());
                        addTapi.setUpdateBy(UserUtil.getLoginUser().getUsername());
                        tApiService.insertSelective(addTapi);
                    } else {
                        TApi editTapi = buildTapiRequestAndResp(listByOperationId.get(0),it2,content,requestUrl,basePath,path.getKey(),requestMethod,definitinMap,version,definitinMapOld);
                        editTapi.setUpdateBy(UserUtil.getLoginUser().getUsername());
                        //修改数据
                        tApiService.updateByPrimaryKeySelective(editTapi);
                    }
                }
            }
        }
    }

    private TApi buildTapiRequestAndResp(TApi tApi,Iterator<Map.Entry<String, Object>> it2,Map<String, Object> content, String requestUrl,
                                         String basePath,String pathKey,String requestMethod,Map<String, Map<String, Object>> definitinMap,
                                         String version,Map<String, SwaggerModelAttr> definitinMapOld) {
        //服务名称 
        String serviceName = String.valueOf(content.get("summary"));
        //该服务的操作id 
        String operationId = String.valueOf(content.get("operationId"));
        //标签名称
        List<String> tags = (ArrayList) content.get("tags");
        List<TApiSuite> tApiSuites = tApiSuiteService.findByNameAndProjectId(tags.get(0),tApi.getProjectId());
        //请求体 
        List<LinkedHashMap> parametersList = (ArrayList) content.get("parameters");
        //响应Code体 
        Map<String, Object> responsesList = (Map<String, Object>) content.get("responses");
        if (!"".equals(content.get("description")) && content.get("description") != null) {
            tApi.setRemark(String.valueOf(content.get("description")));
        }
        //请求参数格式，类似于 multipart/form-data 
        String contentType = "";
        List<String> consumes = (List) content.get("consumes");
        if (consumes != null && consumes.size() > 0) {
            contentType = StringUtils.join(consumes, ",");
        }
        //返回参数格式，类似于 application/json 
        String callContentType = "";
        List<String> produces = (List) content.get("produces");
        if (produces != null){
            List<String> newProduces = new ArrayList<>();
            for (String produce : produces) {
                String newProduce = "";
                if ("*/*".equals(produce) || "".equals(produce)) {
                    newProduce = "application/json";
                } else {
                    newProduce = produce;
                }
                newProduces.add(newProduce);
            }
            if (newProduces.size() > 0) {
                callContentType = StringUtils.join(newProduces, ",");
            }
        }
        //服务版本默认为1.0
        String serviceVersion = "1.0";
        serviceVersion = StringUtils.defaultIfBlank(version, serviceVersion);

        //若operationId不存在库中====>才进行后续的添加操作 
        //封装serviceResource表 
        tApi.setName(serviceName);

        tApi.setDomain(requestUrl);
        String path = basePath == null || basePath.equals("/") ? pathKey : StringUtils.join(basePath,pathKey);
        tApi.setPath(path);
        tApi.setMethod(requestMethod);
        tApi.setApiSuiteId(tApiSuites.get(0).getId());
        tApi.setEnvId(-1L);
//        tApi.setContentType(contentType);  //请求参数格式
//        tApi.setCallContentType(callContentType);  //返回参数格式
//        tApi.setServiceVersion(serviceVersion);   //版本号
//        tApi.setIsValid(1);  //是否生效
//        tApi.setIsRelease(0);
//        tApi.setIsDelete(0); //是否删除
        //添加操作id 
        tApi.setOperationId(content.get("operationId") == null ? null:operationId);
        //处理parametersList数据转为Tapi表List对象 by
        processRequestList(parametersList, definitinMap,tApi);
        //处理responsesList数据转为Tapi表对象
        tApi = processResponseStatusList(tApi,responsesList, definitinMap);
//        取出来状态是200时的返回值 
        Map<String, Object> responsesObj = (Map<String, Object>) responsesList.get("200");
        if (responsesObj != null && responsesObj.get(SCHEMA_VAL) != null) {
            //处理相应的返回值 
            SwaggerModelAttr swaggerModelAttr = processResponseModelAttrs(responsesObj, definitinMapOld);
            //拿到properties数据，这个List里面就是需要的返回值数据 
            List<SwaggerModelAttr> propertiesList = swaggerModelAttr.getProperties();
            //5.添加数据到ServiceResponse表(传递propertiesList和主表的id) 
//            addServiceResponse(propertiesList, thisResourceId, gmtTenant);
        }
        return tApi;
    }

    /**
     * @param responsesList
     * @param definitionMap
     * @return java.util.List<net.evecom.scplatform.openapi.entity.ResponseStatus>
     * @author Torres Liu
     * @description //TODO 处理返回状态码CodeList（像200、404、401...）
     * @date 2020/4/24 5:56 下午
     **/
    private TApi processResponseStatusList(TApi tApi,Map<String, Object> responsesList, Map<String, Map<String, Object>> definitionMap) {
        Iterator<Map.Entry<String, Object>> resIt = responsesList.entrySet().iterator();
        while (resIt.hasNext()) {
            Map.Entry<String, Object> entry = resIt.next();
            //声明个响应状态码实体
            //开始迭代 状态码200 201 401 403 404 等等 
            tApi.setRespStatusCode(entry.getKey());
            //获取response的value 像---> {description: "OK", schema: {$ref: "#/definitions/CommonResp«string»"}}
            LinkedHashMap<String, Object> statusCodeInfo = (LinkedHashMap) entry.getValue();
            //setDescription
            tApi.setRespStatusDesc(String.valueOf(statusCodeInfo.get("description")));
            if ("200".equals(entry.getKey())) {
                Object schema = statusCodeInfo.get("schema");
                if (schema != null && ((LinkedHashMap) schema).get("$ref") != null) {
                    //定义一个存储definition的map
                    Map<String, Object> myHashMap = new HashMap<>(2000);
                    Map<String, Object> myHashMap2 = new HashMap<>(2000);
                    //如果schema不为null，开始解析$ref ---> $ref: "#/definitions/CommonResp«string»"
                    Object ref = ((LinkedHashMap) schema).get("$ref");
                    //将取到的ref的值放入definitionMap作为key去查询该definitions的具体内容
                    Map<String, Object> mapByRef1 = definitionMap.get(ref);
                    //获取到该definitions中的properties字段内容（里面是code、data、msg）
                    Map<String, Object> properties = (Map<String, Object>) mapByRef1.get("properties");
                    //将properties拿来迭代，继续后续逻辑...
                    Iterator<Map.Entry<String, Object>> itProperties = properties.entrySet().iterator();
                    while (itProperties.hasNext()) {
                        //拿到entry对象，其中entryProp的key 是 code、data、msg
                        Map.Entry<String, Object> entryProp = itProperties.next();
                        //取到entryProp的value
                        Map<String, Object> valueMap = (Map<String, Object>) entryProp.getValue();
                        //其中如果是data，那可能里面还存在$ref
                        if (valueMap.get("$ref") != null || valueMap.get("items") != null) {
                            //如果存在 继续取出$ref的值 ---> 如 #/definitions/PageInfo«ScFile对象»
                            Object refValue = valueMap.get("$ref");
                            Map<String, Object> thisItems = (Map<String, Object>) valueMap.get("items");
                            Object refValues = (refValue != null) ? refValue : thisItems.get("$ref");
                            //继续将refValue作为key通过definitionMap来获取definitions
                            Map<String, Object> mapByRefValue = definitionMap.get(refValues);
                            if (mapByRefValue != null) {
                                //继续获取该definitions中的properties的值
                                Map<String, Object> propertiesMap = (Map<String, Object>) mapByRefValue.get("properties");
                                if (propertiesMap != null) {
                                    //将properties中的值进行迭代
                                    Iterator<Map.Entry<String, Object>> itProp = propertiesMap.entrySet().iterator();
                                    while (itProp.hasNext()) {
                                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                                        String dataFormat = simpleDateFormat.format(new Date());
                                        //取到单个值 ----> 如 endRow: {type: "integer", format: "int32"}
                                        Map.Entry<String, Object> entryIt = itProp.next();
                                        // entryIt.getKey()= endRow ; entryIt.getValue() = {type: "integer", format: "int32"}
                                        Map<String, Object> itValue = (Map<String, Object>) entryIt.getValue();
                                        String type = (String) itValue.get("type");
                                        if (!StringUtils.isBlank(type)) {
                                            switch (type) {
                                                case "string":
                                                    if (itValue.get(FORMAT_VAL) != null && !"".equals(itValue.get(FORMAT_VAL))) {
                                                        String format = (String) itValue.get("format");
                                                        if ("date-time".equals(format) || "dateTime".equals(format)) {
                                                            myHashMap2.put(entryIt.getKey(), dataFormat);
                                                        }
                                                    } else {
                                                        myHashMap2.put(entryIt.getKey(), "string");
                                                    }
                                                    break;
                                                case "integer":
                                                    myHashMap2.put(entryIt.getKey(), 0);
                                                    break;
                                                case "number":
                                                    myHashMap2.put(entryIt.getKey(), 0.0);
                                                    break;
                                                case "boolean":
                                                    myHashMap2.put(entryIt.getKey(), true);
                                                    break;
                                                case "array":
                                                    Integer initNum = 0;
                                                    //开始调用--->递归算法逻辑
                                                    ifArrayRecursion(itValue, definitionMap, dataFormat, myHashMap2, entryIt, initNum);
                                                    break;
                                                default:
                                                    myHashMap2.put(entryIt.getKey(), null);
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                            //将myHashMap2存入data
                            myHashMap.put(entryProp.getKey(), myHashMap2);
                        } else {
                            //不存在ref的直接存入map中
                            if (valueMap.get("type") != null) {
                                //拿到type的值
                                String type = (String) valueMap.get("type");
                                switch (type) {
                                    case "string":
                                        myHashMap.put(entryProp.getKey(), "string");
                                        break;
                                    case "integer":
                                        myHashMap.put(entryProp.getKey(), 0);
                                        break;
                                    case "number":
                                        myHashMap.put(entryProp.getKey(), 0.0);
                                        break;
                                    case "boolean":
                                        myHashMap.put(entryProp.getKey(), true);
                                        break;
                                    default:
                                        myHashMap.put(entryProp.getKey(), new Object());
                                        break;
                                }
                            }
                        }
                    }
                    tApi.setRespStatusRemark(JSON.toJSONString(myHashMap));
                }
            }
        }
        return tApi;
    }


    /**
     * @param map
     * @return java.util.Map<java.lang.String, net.evecom.scplatform.openapi.entity.SwaggerModelAttr>
     * @author Torres Liu
     * @description //TODO 解析Definitions
     * @date 2020/4/24 5:55 下午
     **/
    private Map<String, SwaggerModelAttr> parseDefinitions(Map<String, Object> map) {
        Map<String, Map<String, Object>> definitions = (Map<String, Map<String, Object>>) map.get("definitions");
        Map<String, SwaggerModelAttr> definitinMap = new HashMap<>(256);
        if (definitions != null) {
            Iterator<String> modelNameIt = definitions.keySet().iterator();
            while (modelNameIt.hasNext()) {
                String modeName = modelNameIt.next();
                Map<String, Object> modeProperties = (Map<String, Object>) definitions.get(modeName).get("properties");
                if (modeProperties == null) {
                    continue;
                }
                Iterator<Map.Entry<String, Object>> mIt = modeProperties.entrySet().iterator();

                List<SwaggerModelAttr> attrList = new ArrayList<>();

                //解析属性 
                while (mIt.hasNext()) {
                    Map.Entry<String, Object> mEntry = mIt.next();
                    Map<String, Object> attrInfoMap = (Map<String, Object>) mEntry.getValue();
                    SwaggerModelAttr modeAttr = new SwaggerModelAttr();
                    modeAttr.setName(mEntry.getKey());
                    modeAttr.setType((String) attrInfoMap.get("type"));
                    if (attrInfoMap.get(FORMAT_VAL) != null) {
                        modeAttr.setType(modeAttr.getType() + "(" + attrInfoMap.get("format") + ")");
                    }
                    modeAttr.setType(StringUtils.defaultIfBlank(modeAttr.getType(), "object"));
                    modeAttr.setDescription((String) attrInfoMap.get("description"));
                    attrList.add(modeAttr);
                }

                SwaggerModelAttr modeAttr = new SwaggerModelAttr();
                Object title = definitions.get(modeName).get("title");
                Object description = definitions.get(modeName).get("description");
                modeAttr.setClassName(title == null ? "" : title.toString());
                modeAttr.setDescription(description == null ? "" : description.toString());
                modeAttr.setProperties(attrList);
                definitinMap.put("#/definitions/" + modeName, modeAttr);
            }
        }
        return definitinMap;
    }

    /**
     * @param map
     * @return java.util.Map<java.lang.String, java.util.Map < java.lang.String, java.lang.Object>>
     * @author Torres Liu
     * @description //TODO 解析Definitions---->new
     * @date 2020/4/24 5:55 下午
     **/
    private Map<String, Map<String, Object>> newParseDefinitions(Map<String, Object> map) {
        Map<String, Map<String, Object>> definitions = (Map<String, Map<String, Object>>) map.get("definitions");
        Map<String, Map<String, Object>> definitinMap = new HashMap<>(256);
        if (definitions != null) {
            Iterator<String> modelNameIt = definitions.keySet().iterator();
            while (modelNameIt.hasNext()) {
                String modeName = modelNameIt.next();
                Map<String, Object> modeProperties = definitions.get(modeName);

                definitinMap.put("#/definitions/" + modeName, modeProperties);
            }
        }
        return definitinMap;
    }


    /**
     * @param parameters
     * @param definitionMap
     * @return java.util.List<net.evecom.scplatform.openapi.entity.ServiceRequest>
     * @author Torres Liu
     * @description //TODO 处理请求List
     * @date 2020/4/24 5:56 下午
     **/
    private void processRequestList(List<LinkedHashMap> parameters, Map<String, Map<String, Object>> definitionMap,TApi tApi) {
        Map<String, Object> myHashMap = new HashMap<>(2000);
        if (!CollectionUtils.isEmpty(parameters)) {
            List<Header> headers = new ArrayList<>();
            List<Map<String, Object>> bodyJson = new ArrayList<>();
            List<Query> queries = new ArrayList<>();
            List<Query> paths = new ArrayList<>();

            for (Map<String, Object> param : parameters) {
                Object in = param.get("in");
                // 考虑对象参数类型 
                if (in != null && "body".equals(in)) {
                    Map<String, Object> schema = (Map) param.get("schema");
                    //拿到 ----> #/definitions/文件目录请求对象
                    Object ref = schema.get("$ref");
                    if (ref != null) {
                        Map<String, Object> mapByRefValue = definitionMap.get(ref);
                        if (mapByRefValue != null) {
                            tApi.setReqBodyType("json");
                            Map<String, Object> propertiesMap = (Map<String, Object>) mapByRefValue.get("properties");
                            if (propertiesMap != null) {
                                //将properties中的值进行迭代
                                Iterator<Map.Entry<String, Object>> itProp = propertiesMap.entrySet().iterator();
                                while (itProp.hasNext()) {
                                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                                    String dataFormat = simpleDateFormat.format(new Date());
                                    //取到单个值 ----> 如 endRow: {type: "integer", format: "int32"}
                                    Map.Entry<String, Object> entryIt = itProp.next();
                                    Map<String, Object> itValue = (Map<String, Object>) entryIt.getValue();
                                    String type = (String) itValue.get("type");
                                    if (!StringUtils.isBlank(type)) {
                                        switch (type) {
                                            case "string":
                                                if (itValue.get(FORMAT_VAL) != null && !"".equals(itValue.get(FORMAT_VAL))) {
                                                    String format = (String) itValue.get("format");
                                                    if ("date-time".equals(format) || "dateTime".equals(format)) {
                                                        myHashMap.put(entryIt.getKey(), dataFormat);
                                                    }
                                                } else {
                                                    myHashMap.put(entryIt.getKey(), "string");
                                                }
                                                break;
                                            case "integer":
                                                myHashMap.put(entryIt.getKey(), 0);
                                                break;
                                            case "number":
                                                myHashMap.put(entryIt.getKey(), 0.0);
                                                break;
                                            case "boolean":
                                                myHashMap.put(entryIt.getKey(), true);
                                                break;
                                            case "array":
                                                Integer initNum = 0;
                                                //开始调用--->递归算法逻辑
                                                ifArrayRecursion(itValue, definitionMap, dataFormat, myHashMap, entryIt, initNum);
                                                break;
                                            default:
                                                myHashMap.put(entryIt.getKey(), null);
                                                break;
                                        }
                                    }
                                }
                            }
                        }
                        bodyJson.add(myHashMap);
                    }
                } else if (in != null && in.equals("header")) {
                    //请求头
                    Header header = new Header();
                    header.setKey(String.valueOf(param.get("name")));
                    header.setRemark(String.valueOf(param.get("description")));
                    headers.add(header);
                }else if (in != null && in.equals("query")){
                    Query queryPa = new Query();
                    queryPa.setKey(String.valueOf(param.get("name")));
                    queryPa.setValue(setDefaultValue(String.valueOf(param.get("type"))));
                    queryPa.setType(String.valueOf(param.get("type")));
                    queryPa.setRequired((Boolean) param.get("required"));
                    queries.add(queryPa);
                }else if (in != null && in.equals("path")){
                    Query pathPa = new Query();
                    pathPa.setKey(String.valueOf(param.get("name")));
                    //设置默认值
                    pathPa.setValue(setDefaultValue(String.valueOf(param.get("type"))));;
                    paths.add(pathPa);
                }
            }
            tApi.setReqBodyJson(JSON.toJSONString(bodyJson));
            StringBuffer param = new StringBuffer();
            if (queries.size()>0){
                param.append("?");
                queries.forEach(q->{
                    param.append(q.getKey()).append("=").append(q.getValue()).append("&");
                });
            }
            String queryParam = StringUtils.isNotBlank(param)?param.substring(0,param.length()-1): String.valueOf(param);
            tApi.setReqParam(queryParam);
            tApi.setReqHeader(headers);
            tApi.setReqQuery(queries);
        }
    }

    private String setDefaultValue(String type){
        String value = null;
        switch (type) {
            case "string":
                value = "string";
                break;
            case "integer":
                value = "0";
                break;
            case "number":
                value = "0.0";
                break;
            case "boolean":
                value = "true";
                break;
            default:
                value = "null";
                break;
        }
        return value;
    }

    /**
     * @return net.evecom.scplatform.openapi.entity.SwaggerModelAttr
     * @Author liumingyu
     * @Description //TODO 处理返回属性列表
     * @Date 2020/4/8 6:56 下午
     * @Param [responseObj, definitinMap]
     **/
    private SwaggerModelAttr processResponseModelAttrs(Map<String, Object> responseObj, Map<String, SwaggerModelAttr> definitinMap) {
        Map<String, Object> schema = (Map<String, Object>) responseObj.get("schema");
        String type = (String) schema.get("type");
        String ref = null;
        //数组 
        if (ARRAY_VAL.equals(type)) {
            Map<String, Object> items = (Map<String, Object>) schema.get("items");
            if (items != null && items.get(REF_VAL) != null) {
                ref = (String) items.get(REF_VAL);
            }
        }
        //对象 
        if (schema.get(REF_VAL) != null) {
            ref = (String) schema.get(REF_VAL);
        }

        //其他类型 
        SwaggerModelAttr modelAttr = new SwaggerModelAttr();
        modelAttr.setType(StringUtils.defaultIfBlank(type, StringUtils.EMPTY));

        if (StringUtils.isNotBlank(ref) && definitinMap.get(ref) != null) {
            modelAttr = definitinMap.get(ref);
        }
        return modelAttr;
    }

    /**
     * @param itValue
     * @param definitionMap
     * @param dataFormat
     * @param myHashMapPre
     * @param entryPreIt
     * @param initNums
     * @return void
     * @author Torres Liu
     * @description //TODO ifArray递归算法 [如果参数存在type=array，开始执行该递归逻辑，该递归是为了解析json中多层嵌套array的数据]
     * @date 2020/4/24 5:56 下午
     **/
    private void ifArrayRecursion(Map<String, Object> itValue, Map<String, Map<String, Object>> definitionMap,
                                  String dataFormat, Map<String, Object> myHashMapPre,
                                  Map.Entry<String, Object> entryPreIt, Integer initNums) {
        if (initNums < RECURSION_NUMS) {
            Map<String, Object> newHashMap = new HashMap<>(128);
            ArrayList<Map<String, Object>> newArrayListMap1 = new ArrayList<>();
            ArrayList newArrayListMap2 = new ArrayList();
            //如果为array类型，说明可能还嵌套一层的数据
            Map<String, Object> items = (Map<String, Object>) itValue.get("items");
            if (items.get(REF_VAL) != null || itValue.get(REF_VAL) != null) {
                //获取到items中$ref的值
                String itemsRef = (String) items.get("$ref");
                Object itemsRefs;
                itemsRefs = (itemsRef != null) ? itemsRef : itValue.get(REF_VAL);
                //通过definitionMap获取到itemsRef对应的definitions
                Map<String, Object> itemsRefMap = definitionMap.get(itemsRefs);
                //继续获取properties中的数据
                Map<String, Object> itemsPropertiesMap = (Map<String, Object>) itemsRefMap.get("properties");
                //声明迭代器
                if (itemsPropertiesMap != null) {
                    Iterator<Map.Entry<String, Object>> itemsIterator = itemsPropertiesMap.entrySet().iterator();
                    while (itemsIterator.hasNext()) {
                        //拿到具体对象
                        Map.Entry<String, Object> itemsIt = itemsIterator.next();
                        Map<String, Object> itemsItValue = (Map<String, Object>) itemsIt.getValue();
                        //取到type来为后续类型做判断
                        String itemsType = (String) itemsItValue.get("type");
                        if (!StringUtils.isBlank(itemsType)) {
                            switch (itemsType) {
                                case "string":
                                    if (itemsItValue.get("format") != null && !"".equals(itemsItValue.get("format"))) {
                                        String itemsFormat = (String) itemsItValue.get("format");
                                        if ("date-time".equals(itemsFormat) || "dateTime".equals(itemsFormat)) {
                                            newHashMap.put(itemsIt.getKey(), dataFormat);
                                        }
                                    } else {
                                        newHashMap.put(itemsIt.getKey(), "string");
                                    }
                                    break;
                                case "integer":
                                    newHashMap.put(itemsIt.getKey(), 0);
                                    break;
                                case "number":
                                    newHashMap.put(itemsIt.getKey(), 0.0);
                                    break;
                                case "boolean":
                                    newHashMap.put(itemsIt.getKey(), true);
                                    break;
                                case "array":
                                    Integer nums = initNums + 1;
                                    ifArrayRecursion(itemsItValue, definitionMap, dataFormat, newHashMap, itemsIt, nums);
                                default:
                                    newHashMap.put(itemsIt.getKey(), new Object());
                                    break;
                            }
                        }
                    }
                }
                newArrayListMap1.add(newHashMap);
                myHashMapPre.put(entryPreIt.getKey(), newArrayListMap1);
            } else {
                //没有ref的也要去解析array
                String typeArray = (String) items.get("type");
                switch (typeArray) {
                    case "string":
                        newArrayListMap2.add("string");
                        break;
                    case "integer":
                        newArrayListMap2.add(0);
                        break;
                    case "number":
                        newArrayListMap2.add(0.0);
                        break;
                    case "boolean":
                        newArrayListMap2.add(true);
                        break;
                    default:
                        newArrayListMap2.add(new Object());
                        break;
                }
                myHashMapPre.put(entryPreIt.getKey(), newArrayListMap2);
            }
        } else {
            System.out.println("当前对象递归次数超过199次！！！");
        }
    }

    /**
     * 判断是否为有效url
     *
     * @param urlStr
     * @return boolean
     * @author Torres Liu
     * @description //TODO 判断是否为有效url
     * @date 2020/4/29 5:08 下午
     **/
    private boolean ifUrlValidity(String urlStr) {
        URL url;
        HttpURLConnection con;
        int state = -1;
        try {
            url = new URL(urlStr);
            con = (HttpURLConnection) url.openConnection();
            state = con.getResponseCode();
            if (state != 200) {
                return false;
            }
        } catch (Exception e1) {
            return false;
        }
        return true;
    }

    /**
     * 判断是否为swaggerUrl
     *
     * @param urlStr
     * @return boolean
     * @author Torres Liu
     * @description //TODO 判断是否为swaggerUrl
     * @date 2020/4/29 5:09 下午
     **/
    private boolean ifSwaggerUrl(String urlStr) {
        boolean contains = urlStr.contains("api-docs");
        return contains;
    }

    /**
     * 判断字符串是否为json格式
     *
     * @param jsonStr
     * @return boolean
     * @author Torres Liu
     * @description //TODO 判断字符串是否为json格式
     * @date 2020/4/29 5:09 下午
     **/
    private boolean isJson(String jsonStr) {
        try {
            JSONObject jsonObject = new JSONObject(Boolean.parseBoolean(jsonStr));
            if (jsonObject.toString() == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void swaggerFileImport(MultipartFile file, Long projectId) throws IOException {
        if (file == null){
            throw new IllegalArgumentException("文件不能为空");
        }
        // 获取原始名字
        String fileName = file.getOriginalFilename();
        // 获取后缀名
        String suffixName = fileName != null ? fileName.substring(fileName.lastIndexOf(".")) : null;
        if (".json".equals(suffixName)){
            //先将.json文件转为字符串类型
            File file1 = new File("/"+ fileName);
            //将MultipartFile类型转换为File类型
            FileUtils.copyInputStreamToFile(file.getInputStream(),file1);
            String jsonString = FileUtils.readFileToString(file1, "UTF-8");
            if(!isJson(jsonString)){
                throw new IllegalArgumentException("传入的json格式不正确");
            }
            parseJsonStr(jsonString,projectId);
        }else{
            throw new IllegalArgumentException("传入的文件格式不正确");
        }
    }

}
