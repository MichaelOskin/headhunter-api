package org.headhunter.api.contract;

import org.headhunter.api.exception.ConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;


/**
 * Parses the API contract from an XML file.
 */
public class ApiContractParser {


    /**
     * Parses the API contract from the specified XML file.
     *
     * @param filePath The path to the API contract XML file.
     * @return A map of API parameters, where the key is the field name and the value is the ApiParameter object.
     * @throws ConfigurationException If the file is not found or parsing fails.
     */
    public static Map<String, ApiParameter> parse(String filePath) {
        Map<String, ApiParameter> contract = new LinkedHashMap<>();
        try (InputStream inputStream = new FileInputStream(filePath)) {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(inputStream);
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("parameter");

            for (int i = 0; i < nList.getLength(); i++) {
                Element element = (Element) nList.item(i);
                String apiName = element.getAttribute("apiName");
                String fieldName = element.getAttribute("fieldName");
                contract.put(fieldName, new ApiParameter(apiName, fieldName));
            }
            return contract;
        } catch (FileNotFoundException e) {
            throw new ConfigurationException("API contract file not found: " + filePath, e);
        } catch (Exception e) {
            throw new ConfigurationException("Failed to parse API contract: " + filePath, e);
        }
    }
}