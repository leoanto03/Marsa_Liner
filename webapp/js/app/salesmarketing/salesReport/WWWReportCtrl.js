'use strict';
app.controller('WWWReportCtrl', function($state,$templateCache,$timeout, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,utilsService) {
    $scope.tasklist = [];
    $scope.WWWReportList = [];
    $scope.excelList = [];
    $scope.wwwreport = 
            
        {
            fromDate : '',
            toDate : '',
            ltask : [],
            task : '',
            userId : '',    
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
            estimation:0,
              voyageNo :'',
      voyageBy :'',
      voyageDt:'',
    //booking
      bookingNo:'',
      bookingCreatedBy:'',
      bookingCreatedDt:'',
    //loading
      loadedNo:'',
      loadedBy:'',
      loadedDate:'',
    //quotation
      quotationNo:'',
      quotationDt:'',
      quotationCreatedBy:'',
    //invoice
      invoiceNo:'',
      invoiceDt:'',
      invoiceby:'',
    //revenue
      rccDate:'',
      rccCreatedBy:'',
    //bankReceipt
      voucherNo:'',
      voucherDt:'',  
      voucherBy:'',
    //estimate
      estimateApprovedBy:'',
      estimateApprovedOn:'',
    //dep report
      firstPortBy:'',
      firstPortDate:'',
    
      lastPortBy:'',
      lastPortDate:'',
    //soa sent
      soaBy:'',
      soaDate:'',
      sailingDate:''
            
            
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
    
  $scope.voyageList = function() {
        $http.get('mis/wwwReport/voyageList').success(function(response) {
            console.log("sd")
            console.log(response)
            $scope.voyageList = response.voyageList;
            console.log("voyageList")
            console.log($scope.voyageList)
        });
    };
    
    $scope.getEmployeeList();
    $scope.voyageList();
  
    /*  $http.post("mis/wwwReport/getMainReport" , $scope.wwwreport).success(function(result) {
        console.log("result")
     $scope.WWWReportList = result.wwwReportList;  
        console.log($scope.WWWReportList)
       }).error(function(result) {
           logger.logError("Error Please Try Again");
       });*/
    
    $scope.onSearch = function(wwwreport) {       
        $scope.wwwreport =  wwwreport;
        console.log("pass")
        console.log($scope.wwwreport)
       debugger;
            $http.post("mis/wwwReport/getMainReport" , $scope.wwwreport).success(function(result) {
                console.log("result");
                   console.log(result);
             $scope.WWWReportList = result.list1.wwwReportList;  
                $scope.excelList  = result.list1.wwwReportList;
                console.log($scope.WWWReportList)
               }).error(function(result) {
                   logger.logError("Error Please Try Again");
               });

    }
    
    //excel export 
    $scope.excel=function(){    
        
        var groupHeaderSelectedList= $filter('filter')($scope.messageHeaderList, { visible: true}, true);

        var objWholeData = {

                 'wwwReportList'  :  $scope.excelList,
                 
            };  
                
        console.log("AR excel")
        console.log(objWholeData);
$http.post("mis/wwwReport/generateExcel",objWholeData).success(function(response) {
        
           $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/WWWReport.xlsx" download="WWWReport.xlsx"></a>');
           $("#tbExcelExport").bind('click', function() {
           });
           $('#tbExcelExport').simulateClick('click');

    }).error(function(result) {
        logger.logError("Error Please Try Again");
    });
                  $.fn.simulateClick = function() {
            return this.each(function() {
                if ('createEvent' in document) {
                    var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                    evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                    this.dispatchEvent(evt);
                } else {
                    this.click(); // IE
                }
            });
        }

          
    }
    
    
    
    $scope.timeline  = function(wwwreport) {
        $state.go('app.salesmarketing.wwwReport.list');    

    }

});
app.controller('WWWReportTimelineCtrl', function($state,$templateCache,$timeout, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter,utilsService) {

    
    $scope.tasklist1 = [];
    $scope.rowCollection = [];
    $scope.tasklist2 = [];
    $scope.data = [];
    $scope.listdata = [];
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
    
    
    $scope.addRow = function() {
        debugger;
        var customer = {
                task1id:'',
                task2id:'',
                 days:0
            };
  
    
        $scope.rowCollection.push(customer);
        console.log($scope.rowCollection);
    };
    
            $scope.save  = function() {             
               var objWholeData = {
          
                        'wwwReportList' : $scope.rowCollection
                }
                console.log("objWholeData")
                 console.log(objWholeData)
             $http.post("mis/wwwReport/addWWWReport", objWholeData).success(function(result) {
                    console.log("result")
                    console.log(result)
                    if(result.success == true)
                        {
                        logger.logSuccess("Saved successfully");
                        $state.go('app.salesmarketing.wwwReport');    
                        }
                        
                   }).error(function(result) {
                       logger.logError("Error Please Try Again");
                   });

            }

            $scope.deleteAll = function(displayedCollection) {
                
                
                console.log(displayedCollection)
               for (var i = 0; i < displayedCollection.length; i++) {
                 if (displayedCollection[i].checked && displayedCollection.length > 1) {
                       displayedCollection.splice(i, 1);
                        $scope.rowCollection.splice(i, 1);
                        i = i - 1;
                    }
                    if (displayedCollection.length == 1 && displayedCollection[0].checked) {
                    //  logger.logError("Atleast one POL and POD required");
                        return false;
                    }
                }
            };
  

            $scope.update  = function() {             
               var objWholeData = {
          
                        'wwwReportList' : $scope.rowCollection
                }
                console.log("objWholeData")
                 console.log(objWholeData)
             $http.post("mis/wwwReport/updateWWWReport", objWholeData).success(function(result) {
                    console.log("result")
                    console.log(result)
                    if(result.success == true)
                        {
                        logger.logSuccess("Saved successfully");
                     //   $state.go('app.salesmarketing.wwwReport');    
                        }
                        
                   }).error(function(result) {
                       logger.logError("Error Please Try Again");
                   });

            }
            
           $scope.edit  = function() {         
               $http.post("mis/wwwReport/getEdit").success(function(result) {
                           console.log("result");                                                    
                           $scope.data = result.wwwReportList; 
                           console.log($scope.data);
                           
                          $scope.rowCollection =  $scope.data;
              /*            angular.forEach($scope.data, function(key,index){
                             console.log("$scope.listdata[index]")
                             console.log($scope.listdata[index])
                              $scope.listdata.tas1 =  key.task1id;
                   
                              $scope.listdata[index].tas2 = key.task2id;
                              $scope.listdata[index].tas3 =  key.days;
                       
                          })*/
                          angular.forEach($scope.data, function(key,index){
                              
                              $scope.listdata.push({
                               tas1: key.task1id,
                               tas2: key.task2id,
                               tas3: key.days
                       
                          });
                          });
                        
                              console.log("test")
                              console.log($scope.listdata)
                   }).error(function(result) {
                       logger.logError("Error Please Try Again");
                   });

            }
           $scope.edit();

        $scope.cancel  = function(wwwreport) {
            $state.go('app.salesmarketing.wwwReport');    

        }
        
        
        /*      function defaultValueRenderer(instance, td, row, col, prop, value, cellProperties) {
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
       
    };*/
/*        $scope.data=[{
            "fromtask":'VOYAGE CREATION',
            "voyage":'',
            "booking":'',
            "loading":'',
            "quotation":'',
            "invoice":'',
            "revenue":'',
            "departure":'',
            "bank":'',
            "soa":'',
            "estimation":'',
          },{
              "fromtask":'BOOKING',
              "voyage":'',
              "booking":'',
              "loading":'',
              "quotation":'',
              "invoice":'',
              "revenue":'',
              "departure":'',
              "bank":'',
              "soa":'',
              "estimation":'',
            },{
                "fromtask":'LOADING SUMMARY',
                "voyage":'',
                "booking":'',
                "loading":'',
                "quotation":'',
                "invoice":'',
                "revenue":'',
                "departure":'',
                "bank":'',
                "soa":'',
                "estimation":'',
              },{
                  "fromtask":'QUOTATION CREATION',
                  "voyage":'',
                  "booking":'',
                  "loading":'',
                  "quotation":'',
                  "invoice":'',
                  "revenue":'',
                  "departure":'',
                  "bank":'',
                  "soa":'',
                  "estimation":'',
                },
                {
                    "fromtask":'INVOICE GENERATION',
                    "voyage":'',
                    "booking":'',
                    "loading":'',
                    "quotation":'',
                    "invoice":'',
                    "revenue":'',
                    "departure":'',
                    "bank":'',
                    "soa":'',
                    "estimation":'',
                  },{
                    "fromtask":'REVENUE COMPLETION CLOSURE',
                    "voyage":'',
                    "booking":'',
                    "loading":'',
                    "quotation":'',
                    "invoice":'',
                    "revenue":'',
                    "departure":'',
                    "bank":'',
                    "soa":'',
                    "estimation":'',
                  },{
                      "fromtask":'DEPARTURE REPORT',
                      "voyage":'',
                      "booking":'',
                      "loading":'',
                      "quotation":'',
                      "invoice":'',
                      "revenue":'',
                      "departure":'',
                      "bank":'',
                      "soa":'',
                      "estimation":'',
                    },{
                          "fromtask":'BANK RECEIPT',
                          "voyage":'',
                          "booking":'',
                          "loading":'',
                          "quotation":'',
                          "invoice":'',
                          "revenue":'',
                          "departure":'',
                          "bank":'',
                          "soa":'',
                          "estimation":'',
                        },{
                            "fromtask":'SOA SENT',
                            "voyage":'',
                            "booking":'',
                            "loading":'',
                            "quotation":'',
                            "invoice":'',
                            "revenue":'',
                            "departure":'',
                            "bank":'',
                            "soa":'',
                            "estimation":'',
                          },{
                              "fromtask":'ESTIMATE SUBMISSION REPORT',
                              "voyage":'',
                              "booking":'',
                              "loading":'',
                              "quotation":'',
                              "invoice":'',
                              "revenue":'',
                              "departure":'',
                              "bank":'',
                              "soa":'',
                              "estimation":'',
                            
              }]*/
        
  
   
   
});

