/**
 * 
 * @author 
 * @version 
 */
import java.util.List;
import java.util.ArrayList;
public class ImageViewer
{    
    private ImageViewerGUI gui;     // the Graphical User Interface
    private Album album;
    int sumwidth=0;
    int numrn = 0;
    int flwidth = 0;
    
    /**
     * Set a static dimension size to that of the largest width and height of any image.
     */
    
    public void setmaxdimension() //not working: set dimension to max width and height
    {
        gui = new ImageViewerGUI(this);
        album = new Album("images");
        int i=0;
        int maxnum = album.numberOfImages();
        int maxH = 0;
        int maxW = 0;
        Image current = album.getImage(0);
        while (i<maxnum)
        {
            Image now = album.getImage(i);
            gui.showImage(now);
            int width = now.getWidth();
            int height = now.getHeight();
            if (height>maxH){
                maxH = height;
            }
            if (width>maxW){
                maxW = width;
            }
            i++;
        }
        gui.setImageSize(maxW,maxH);
    }
    
    
    
    /**
     * Create an ImageViewer and display its GUI on screen.
     */
    public ImageViewer() // initialises the first image
    {
        setmaxdimension();
        //gui = new ImageViewerGUI(this);
        //album = new Album("images");
        Image no1 = album.getImage(0);
        gui.showImage(no1);
        String imgname = no1.getName();
        gui.showName(imgname);
        int height = no1.getHeight();
        int width = no1.getWidth();
        gui.showStatus(height+" pixels X "+width+" pixels");
        int flwidth = no1.getWidth();
        sumwidth = (sumwidth+flwidth);
    }

    int counter = 0;
    int noofviews = 1;
    
    /**
     * Returns a value of the average image width in int.
     */
    public int averageImageWidth()  //calculates avg width of all images viewed
    {   
        int avgwidth = (sumwidth/noofviews);
        return avgwidth;
    }
    
    
    /**
     * Goes to the next image, and returns to image 0 from last image using an if statement, also displays height and width
     * of every image.
     */
    
    public void nextImage()
    {
        counter++;
        int maxnum = album.numberOfImages();
        if (counter == maxnum){
            counter = 0;
        }
        Image current = album.getImage(counter);
        gui.showImage(current);
        String imgname = current.getName();
        gui.showName(imgname);
        int height = current.getHeight();
        int width = current.getWidth();
        gui.showStatus(height+" pixels X "+width+" pixels");
        noofviews++;
        int flwidth = current.getWidth();
        sumwidth = (sumwidth+flwidth);
        //just used to check if average image works
        //int widthnew = averageImageWidth();
        //gui.showStatus("average image width is   "+widthnew);
    }

    /**
     *Goes to the previous image, and returns to last image from image 0e using an if statement, also displays height and 
     *width of every image.
     */
    public void previousImage()
    {
        counter--;
        int maxnum = album.numberOfImages();
        Image current = album.getImage(counter);
        if (counter == 0){
            counter = maxnum;
        }
        gui.showImage(current);
        String imgname = current.getName();
        gui.showName(imgname);
        int height = current.getHeight();
        int width = current.getWidth();
        gui.showStatus(height+" pixels X "+width+" pixels");
        noofviews++;
        int flwidth = current.getWidth();
        sumwidth = (sumwidth+flwidth);
    }

    /**
     * Uses fishEye() method from Image to create a fish eye distortion to the image displayed.
     */
    public void fishEye()
    {
        Image current = album.getImage(counter);
        current.fishEye();
        gui.showImage(current);
    }
    
    /**
     * returns the no of views total including the image displayed when initialising
     */
    public int getNumberOfImagesViewed()
    {
        return noofviews;
    }
    
    
}
