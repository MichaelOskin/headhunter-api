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
import java.util.ArrayList;
import java.util.List;


/**
 * Parses the output contract from an XML file.
 */
public class OutputContractParser {


    /**
     * Parses the output contract from the specified XML file.
     *
     * @param filePath The path to the output contract XML file.
     * @return A list of OutputColumn objects.
     * @throws ConfigurationException If the file is not found or parsing fails.
     */
    public static List<OutputColumn> parse(String filePath) {
        List<OutputColumn> columns = new ArrayList<>();
        try (InputStream inputStream = new FileInputStream(filePath)) {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(inputStream);
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("field");

            for (int i = 0; i < nList.getLength(); i++) {
                Element element = (Element) nList.item(i);
                String name = element.getAttribute("name");
                String header = element.getAttribute("header");
                columns.add(new OutputColumn(name, header));
            }
            return columns;
        } catch (FileNotFoundException e) {
            throw new ConfigurationException("Output contract file not found: " + filePath, e);
        } catch (Exception e) {
            throw new ConfigurationException("Failed to parse output contract: " + filePath, e);
        }
    }
}
