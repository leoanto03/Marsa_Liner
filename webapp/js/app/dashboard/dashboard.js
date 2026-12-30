app.config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {
       $urlRouterProvider.otherwise('home/dashboard');
       $stateProvider.state('app', {
           abstract : true,
           views : {
               root : {
                   templateUrl : 'homepagelayout'
               }
           }
       });
} ]);