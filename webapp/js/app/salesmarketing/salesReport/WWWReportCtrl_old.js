'use strict';
app.controller('WWWReportCtrl', function($state,$templateCache,$timeout, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,utilsService) {
    $scope.tasklist = [];
    $scope.wwwreport = 
            
        {
            fromDate : '',
            toDate : '',
            ltask : [],
            task : '',
            empid : '',    
            fromtask:'',
            voyage:0,
            booking:0,
            loading:0,
            quotation:0,    
            invoice:0,
            revenue:0,
            departure:0,
            bank :0,
            soa:0,
            estimation:0
            
            
           }
     $scope.tasklist = [ 
                                 
    {
        text : 'BOOKING',
        id : 'BOOKING'
    }, {
        text : 'LOADING APPROVAL',
        id : 'LOADING'
    }, {
        text : 'VOYAGE CREATION',
        id : 'VOYAGRCREATION'
    }, {
        text : 'QUOTATION CREATION',
        id : 'QUOTATION'
    } 
    , {
        text : 'INVOICE GENERATION',
        id : 'INVOICE'
    }
    , {
        text :'REVENUE COMPLETION CLOSURE',
        id : 'REVENUE'
    }
    , {
        text : 'DEPARTURE REPORT CREATION ',
        id : 'DEPARTURE'
    }
    , {
        text : 'BANK RECEIPT',
        id : 'BANK'
    }
    , {
        text : 'SOA SENT',
        id : 'SOA'
    }
    , {
        text : 'ESTIMATE SUBMISSION REPORT',
        id : 'ESTIMATE'
    }];
    

        $timeout(function() { // You might need this timeout to be sure its
            // run after DOM render.
            $("#taskid").multiselect({
                maxHeight : 200,
                includeSelectAllOption : true,
                selectAllText : 'Select All',
                enableFiltering : true,
                enableCaseInsensitiveFiltering : true,
                filterPlaceholder : 'Search',
                onChange : function(element, checked) {
                    console.log(element);
                    var ct = "";
                    if ($scope.tasklist.length > 0) {
                        console.log($scope.wwwreport.task);
                        $scope.wwwreport.task = '';
                        angular.forEach($scope.wwwreport.ltask, function(item, key) {
                            console.log("pod")
                            console.log(item);
                            if (ct == "") {
                                ct = item.id;
                            } else {
                                ct += "," + item.id;
                            }
                            $scope.wwwreport.task = ct;
                            console.log("pod selected")
                            console.log($scope.wwwreport.task)
                        });
                    }

                    else {
                        $scope.podList = [];
                        $scope.podList = 'Select';
                    }
                }
            });
            $("#pod").parent().find('.btn-group #multiseleccompanyCodet-button').addClass('width_100 input-sm line-height-5');
        }, 2, false);

   
    $scope.getEmployeeList = function() {
        $http.get('app/auditlog/employeelist').success(function(response) {
            $scope.employeeList = response.employeeList;
            console.log("emp")
            console.log($scope.employeeList)
        });
    };
    
    $scope.getEmployeeList();
    
    $scope.onSearch = function(wwwreport) {
        console.log("revenue register  search");
        console.log(wwwreport);

/*        $http.post("app/wwwreport/getReport", wwwreport).success(function(response) {

           $scope.rowCollection = response.lrevenueregisterlist;
            console.log("final result")
            console.log($scope.rowCollection)
            $scope.excelList = response.lrevenueregisterlist;

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });*/

    }
    
    $scope.timeline  = function(wwwreport) {
        $state.go('app.salesmarketing.wwwReport.list');    

    }

});
app.controller('WWWReportTimelineCtrl', function($state,$templateCache,$timeout, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,utilsService) {
    $scope.tasklist1 = [];
    $scope.tasklist2 = [];
    $scope.wwwreport = 
            
        {
            days : '',
            task1id: '',
            task2id : '',
                fromtask:'',
                voyage:0,
                booking:0,
                loading:0,
                quotation:0,    
                invoice:0,
                revenue:0,
                departure:0,
                bank :0,
                soa:0,
                estimation:0
            
           }

    
     $scope.tasklist1 = [ 
        
       {
       text : 'VOYAGE CREATION',
       id : 'VOYAGRCREATION',
       task1id : 'VOYAGRCREATION'
       },
    {
        text : 'BOOKING',
        id : 'BOOKING',
        task1id : 'BOOKING'
    }, {
        text : 'LOADING APPROVAL',
        id : 'LOADING',
        task1id : 'LOADING'
    },  {
        text : 'QUOTATION CREATION',
        id : 'QUOTATION',
        task1id : 'QUOTATION'
    } 
    , {
        text : 'INVOICE GENERATION',
        id : 'INVOICE',
        task1id : 'INVOICE'
    }
    , {
        text :'REVENUE COMPLETION CLOSURE',
        id : 'REVENUE',
        task1id : 'REVENUE'
    }
    , {
        text : 'DEPARTURE REPORT CREATION',
        id : 'DEPARTURE',
        task1id : 'DEPARTURE'
    }
    , {
        text : 'BANK RECEIPT',
        id : 'BANK',
        task1id : 'BANK'
    }
    , {
        text : 'SOA SENT',
        id : 'SOA',
        task1id : 'SOA'
    }
    , {
        text : 'ESTIMATE SUBMISSION REPORT',
        id : 'ESTIMATE',
        task1id : 'ESTIMATE'
    }];
    $scope.tasklist2 = [ 
                        
                        {
                            text : 'VOYAGE CREATION',
                            id : 'VOYAGRCREATION',
                            task2id : 'VOYAGRCREATION'
                        },
                        {
                            text : 'BOOKING',
                            id : 'BOOKING',
                            task2id : 'BOOKING'
                        }, {
                            text : 'LOADING APPROVAL',
                            id : 'LOADING',
                            task2id : 'LOADING'
                        }, {
                            text : 'QUOTATION CREATION',
                            id : 'QUOTATION',
                            task2id : 'QUOTATION'
                        } 
                        , {
                            text : 'INVOICE GENERATION',
                            id : 'INVOICE',
                            task2id : 'INVOICE'
                        }
                        , {
                            text :'REVENUE COMPLETION CLOSURE',
                            id : 'REVENUE',
                            task2id : 'REVENUE'
                        }
                        , {
                            text : 'DEPARTURE REPORT CREATION',
                            id : 'DEPARTURE',
                            task2id : 'DEPARTURE'
                        }
                        , {
                            text : 'BANK RECEIPT',
                            id : 'BANK',
                            task2id : 'BANK'
                        }
                        , {
                            text : 'SOA SENT',
                            id : 'SOA',
                            task2id : 'SOA'
                        }
                        , {
                            text : 'ESTIMATE SUBMISSION REPORT',
                            id : 'ESTIMATE',
                            task2id : 'ESTIMATE'
                        }];
    
         
       $scope.handData =  [{fromtask:'V',voyage:0,booking:0,loading:0,quotation:0,invoice:0,revenue:0,departure:0,bank :0,soa:0,estimation:0},
                            {fromtask:'B',voyage:0,booking:0,loading:0,quotation:0,invoice:0,revenue:0,departure:0,bank :0,soa:0,estimation:0},
                            {fromtask:'L',voyage:0,booking:0,loading:0,quotation:0,invoice:0,revenue:0,departure:0,bank :0,soa:0,estimation:0},
                            {fromtask:'Q',voyage:0,booking:0,loading:0,quotation:0,invoice:0,revenue:0,departure:0,bank :0,soa:0,estimation:0},
                            {fromtask:'IG',voyage:0,booking:0,loading:0,quotation:0,invoice:0,revenue:0,departure:0,bank :0,soa:0,estimation:0},
                            {fromtask:'RCC',voyage:0,booking:0,loading:0,quotation:0,invoice:0,revenue:0,departure:0,bank :0,soa:0,estimation:0},
                            {fromtask:'DR',voyage:0,booking:0,loading:0,quotation:0,invoice:0,revenue:0,departure:0,bank :0,soa:0,estimation:0},
                            {fromtask:'BR',voyage:0,booking:0,loading:0,quotation:0,invoice:0,revenue:0,departure:0,bank :0,soa:0,estimation:0}, 
                            {fromtask:'SS',voyage:0,booking:0,loading:0,quotation:0,invoice:0,revenue:0,departure:0,bank :0,soa:0,estimation:0},
                            {fromtask:'ES',voyage:0,booking:0,loading:0,quotation:0,invoice:0,revenue:0,departure:0,bank :0,soa:0,estimation:0}]
       console.log("data")
       console.log( $scope.handData)
       
            var bookingHandson ;
         
            $http.post("mis/wwwReport/getList").success(function(result) {  
                console.log("result")
                  console.log(result.displaylist)
               $scope.handData = $scope.handData;
             var container = document.getElementById('timelinehandson'), save = $('save');
              bookingHandson = new Handsontable(container, {
           
                  data : $scope.handData,
                  colWidths : [ 200,150, 150,150,150, 200, 150, 150, 150,150,200  ],
                  stretchH : 'all',
                  contextMenu : true,
                  startRows: 10,
                  startCols: 10,
                  cells: function (row, col, prop) {
                  var cellProperties = {};
                  cellProperties.renderer = defaultValueRenderer;
                  return cellProperties;
                   }, 
                   colHeaders : [ '', 'VOYAGE CREATION', 'BOOKING', 'LOADING APPROVAL', 'QUOTATION CREATION', 'INVOICE GENERATION', 'RCC','DEPARTURE REPORT','BANK RECEIPT','SOA SENT','ESTIMATE SUBMISSION REPORT'],
                   columns : [
                              {
                       data : 'empty',
                       type : 'numeric'
                   }, {
                       data : 'voyage',
                       type : 'numeric'
                   }, {
                       data : 'booking',
                       type : 'numeric'
                   },
                   {
                       data : 'loading',
                       type : 'numeric'
                   },
                   {
                       data : 'quotation',
                       type : 'numeric'
                   }, {
                       data : 'invoice',
                       type : 'numeric'
                   }, {
                       data : 'revenue',
                       type : 'numeric'
                   }, {
                       data : 'departure',
                       type : 'numeric'
                   }, {
                       data : 'bank',
                       type : 'numeric'
                   }, {
                       data : 'soa',
                       type : 'numeric'
                   }
                   , {
                       data : 'estimation',
                       type : 'numeric'
                   }
                 ], 
             
                  afterChange : function(change, source) {                   
                       if (source === 'loadData') {
                           return;
                       } else {
                           debugger;
                             var rownum = change[0][0];      
                             var colIndex=rownum;       
                            
                            if( change[0][1] == 'voyage' || change[0][1] == 'booking' ||change[0][1] == 'loading' ||change[0][1] == 'quotation'
                                ||change[0][1] == 'invoice' ||change[0][1] == 'revenue' ||change[0][1] == 'departure' ||change[0][1] == 'bank'
                                   ||change[0][1] == 'soa' ||change[0][1] == 'estimation' )
                            {
                              var v = (bookingHandson.getDataAtRowProp(colIndex, 'voyage') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'voyage'); 
                              var b = (bookingHandson.getDataAtRowProp(colIndex, 'booking') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'booking'); 
                              var l = (bookingHandson.getDataAtRowProp(colIndex, 'loading') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'loading'); 
                              var q = (bookingHandson.getDataAtRowProp(colIndex, 'quotation') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'quotation'); 
                              var i = (bookingHandson.getDataAtRowProp(colIndex, 'invoice') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'invoice'); 
                              var r = (bookingHandson.getDataAtRowProp(colIndex, 'revenue') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'revenue'); 
                              var d = (bookingHandson.getDataAtRowProp(colIndex, 'departure') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'departure'); 
                              var b = (bookingHandson.getDataAtRowProp(colIndex, 'bank') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'bank'); 
                              var s = (bookingHandson.getDataAtRowProp(colIndex, 'soa') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'soa'); 
                              var e = (bookingHandson.getDataAtRowProp(colIndex, 'estimation') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'estimation'); 
                            }
                       }
                   }

                   
        });
            

            }).error(function(result) {
                logger.logError("Error Please Try Again");
            }); 
            
            $scope.save  = function() {
             
                var objWholeData = {
          
                        'wwwReportList' : bookingHandson.getData()
                   };
                console.log("objWholeData")
                 console.log(objWholeData)
                $http.post("mis/wwwReport/addWWWReport", objWholeData).success(function(result) {
                    console.log("result")
                    console.log(result)
                    if(result == true)
                        {
                        logger.logSuccess("Saved successfully");
                        }
                        
                   }).error(function(result) {
                       logger.logError("Error Please Try Again");
                   });

            }
      
      function defaultValueRenderer(instance, td, row, col, prop, value, cellProperties) {
          var args = arguments;
          var cellProperties = {}; 
          
             var args = arguments;
          if (args[2] == 0 && args[3] == 0)  {               
              td.style.background = '#42a5f5';
               readOnly: true
          }

            if (args[2] == 0 && args[3] == 0)  {  
                args[5] = ["VOYAGE CREATION"];             
                td.style.background = '#42a5f5';
              }
            if (args[2] ==1 && args[3] == 0)  { 
                args[5] = ["BOOKING"];
                td.style.background = '#42a5f5';
              }
            if (args[2] == 2 && args[3] == 0)  {               
                args[5] = ["LOADING APPROVAL"];
                td.style.background = '#42a5f5';
              }
            if (args[2] == 3 && args[3] == 0)  {               
                args[5] = ["QUOTATION CREATION"];
                td.style.background = '#42a5f5';
              }
            if (args[2] == 4 && args[3] == 0)  {               
                args[5] = ["INVOICE CREATION"];
                td.style.background = '#42a5f5';
              }
            if (args[2] == 5 && args[3] == 0)  {               
                args[5] = ["REVENUE COMPLETION CLOSURE"];
                td.style.background = '#42a5f5';
              }
            if (args[2] == 6 && args[3] == 0)  {               
                args[5] = ["DEPARTURE REPORT CREATION"];
                td.style.background = '#42a5f5';
              }
            if (args[2] == 7 && args[3] == 0)  {               
                args[5] = ["BANK RECEIPT"];
                td.style.background = '#42a5f5';
              }
            if (args[2] == 8 && args[3] == 0)  {               
                args[5] = ["SOA SENT"];
                td.style.background = '#42a5f5';
              }
            if (args[2] == 9 && args[3] == 0)  {               
                args[5] = ["ESTIMATE SUBMISSION REPORT"];
                td.style.background = '#42a5f5';
              }
            Handsontable.renderers.TextRenderer.apply(this, args);
         
      };

        $scope.cancel  = function(wwwreport) {
            $state.go('app.salesmarketing.wwwReport');    

        }
   
   
});


