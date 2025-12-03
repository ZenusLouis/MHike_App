using Microsoft.Maui;
using Microsoft.Maui.Controls;

namespace MHike;

public partial class App : Application
{
    public App()
    {
        InitializeComponent();
    }

    protected override Window CreateWindow(IActivationState? activationState)
    {
        var mainPage = new NavigationPage(new MainPage());
        return new Window(mainPage);
    }
}
