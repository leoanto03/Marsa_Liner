angular.module('app').config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {

    $stateProvider.state('app.mis', {
        abstract : true,
        data : {
            title : 'MIS'
        }
    });

    $stateProvider.state('app.mis.vesselFinDetail', {
        abstract : true,
        data : {
            title : 'Vessel Fin Detail'
        }
    })
    
    

    .state('app.mis.vesselFinDetail.list', {
        url : '/mis/vesselFinDetail/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'vslFinListCtrl',
                templateUrl : 'views/mis/vesselFinance',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/mis/vesselFinance.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    .state('app.mis.vesselFinDetail.view', {
        url : '/mis/vesselFinDetail/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'vslFinViewCtrl',
                templateUrl : 'views/mis/vesselFinanceView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/mis/vesselFinance.js' ]);
                    } ]
                }
            }
        }

    })

    // Chairman's Dashboard -- fleet map + key figures (MIS > Management).
    // Leaflet is loaded by the controller, not here, so the screen still opens without it.
    $stateProvider.state('app.mis.chairmanDashboard', {
        abstract : true,
        data : {
            title : "Chairman's Dashboard"
        }
    })

    .state('app.mis.chairmanDashboard.view', {
        url : '/mis/chairmanDashboard/view?asOn',
        data : {
            title : "Chairman's Dashboard"
        },
        views : {
            "content@app" : {
                controller : 'chairmanDashboardCtrl',
                templateUrl : 'views/mis/chairmanDashboard/chairmanDashboard',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'css/chairmanDashboard.css',
                                                  'js/app/mis/chairmanDashboard/chairmanDashboardCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    
} ]);
