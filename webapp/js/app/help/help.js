angular.module('app').config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {

    $stateProvider.state('app.help', {
        abstract : true,
        data : {
            title : 'Help'
        }
    })
    
        $stateProvider.state('app.help.changeLog', {
        abstract : true,
        data : {
            title : 'Help'
        }
    })
    .state('app.help.faq', {
        url : '/help/faq',
        data : {
            title : 'FAQ'
        },
        views : {
            "content@app" : {
                controller : 'FAQCtrl',
                templateUrl : 'views/help/faqView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/help/faq/faqViewCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.help.feederwiki', {
        url : '/help/feederwiki',
        data : {
            title : 'WIKI'
        },
        views : {
            "content@app" : {
                controller : 'wikiCtrl',
                templateUrl : 'views/help/FeederWiki',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/help/wiki/feederWikiCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    //Change Log
    
    .state('app.help.changeLog.list', {
        url : '/help/changeLog/list',
        data : {
            title : 'Change Log'
        },
        views : {
            "content@app" : {
                controller : 'changeLogListCtrl',
                templateUrl : 'views/help/changelog/changelogList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/help/changelog/changelogCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
        .state('app.help.changeLog.add', {
        url : '/help/changeLog/add',
        data : {
            title : 'Change Log '
        },
        views : {
            "content@app" : {
                controller : 'changeLogAddCtrl',
                templateUrl : 'views/help/changelog/changelogAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/help/changelog/changelogCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.help.changeLog.edit', {
        url : '/help/changeLog/edit/:refNo',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'changeLogAddCtrl',
                templateUrl : 'views/help/changelog/changelogAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/help/changelog/changelogCtrl.js' ]);
                    } ]

                }
            }
        }

    })
    .state('app.help.changeLog.view', {
        url : '/help/changeLog/view/:refNo',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'changeLogViewCtrl',
                templateUrl : 'views/help/changelog/changelogView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/help/changelog/changelogCtrl.js' ]);
                    } ]

                }
            }
        }

    })
    
} ]);