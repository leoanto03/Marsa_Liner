'use strict';
app.controller('slotswapaccountingAddCtrl', function($scope, $state, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService, validationService,toaster,$timeout,$filter) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.rowCollection1 = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.edit = true;
    $scope.edit1 = true;
    $scope.head = true; 
    
    
    //model
    $scope.slotswapaccount={    
            statusName :'',
            swapaName :'',
            swapaoperatorName:'',
            swapbName:'',
            swapboperatorName:'',
            weekselect :'',
            slotswapaccountList:[
                               {id:0,
                                   weekselect :'',
                                   avessel:'',                                  
                                   avoyage:'',
                                   aswapwe:'',
                                   astexus:'',
                                   anationalapp:'',
                                   bvessel:'',
                                   bvoyage:'',
                                   bswapbwe:'',
                                   bstexusb:'',
                                   bnationalapp:'',
                                   swapweList:[{
                                        id : '0',
                                        text : 'E'
                                    }, {
                                        id : '1',
                                        text : 'W'
                                    }],
                                weightslab:[{wid:0,
                                    inbvessel:'',
                                    inbvoyage:'',
                                    inbswapwe:'',
                                    inbstexus:'',
                                    inbnationalapp:'',
                                    }]}
                               ]
    }
    
    //model ends



    $scope.addslab=function(row,index){
        $scope.max=$scope.max+1;
        var json={
            wid:$scope.max,
            inbvessel:'',
            inbvoyage:'',
            inbswapwe:'',
            inbstexus:'',
            inbnationalapp:'',
            swapweList:[{
                id : '0',
                text : 'E'
            }, {
                id : '1',
                text : 'W'
            }]
            
        } 
        if(row.weightslab != null ){
            row.weightslab.push(json); 
        }else{
            $scope.weightslab = [
                           {
                               wid:$scope.max,
                               inbvessel:'',
                               inbvoyage:'',
                               inbswapwe:'',
                               inbstexus:'',
                               inbnationalapp:'',
                               swapweList:[{
                                   id : '0',
                                   text : 'E'
                               }, {
                                   id : '1',
                                   text : 'W'
                               }]
                               
                           
                               
                           }]
            row.weightslab = $scope.weightslab;
        }
    }
    $scope.addRow = function() {     
       
        $scope.max = Math.max.apply(Math,$scope.slotswapaccount.slotswapaccountList.map(function(item){return item.id;}));
        $scope.max=$scope.max+1;
        
        var chargedata = 
        {
                id:$scope.max,
                weekselect :'',
                avessel:'',                                  
                avoyage:'',
                aswapwe:'',
                astexus:'',
                anationalapp:'',
                bvessel:'',
                bvoyage:'',
                bswapbwe:'',
                bstexusb:'',
                bnationalapp:'',
                swapweList:[{
                    id : '0',
                    text : 'E'
                }, {
                    id : '1',
                    text : 'W'
                }],                
                weightslab:[{
                    wid:0,
                    inbvessel:'',
                    inbvoyage:'',
                    inbswapwe:'',
                    inbstexus:'',
                    inbnationalapp:'',
                    }]}

        $scope.slotswapaccount.slotswapaccountList.push(chargedata);
        
       console.log($scope.slotswapaccount);
       
    }
    $scope.removeRow = function() {
        $scope.tablerow = [];
        angular.forEach($scope.slotswapaccount.slotswapaccountList, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.slotswapaccount.slotswapaccountList = $scope.tablerow;
    };
    
    $scope.cancel = function() {
        $state.go("app.finance.transaction.slotswapaccounting.list");
    };



   /* // Reset
    $scope.reset = function() {     
        
        $scope.slotswapaccount.mainserviceName = "";
        $scope.slotswapaccount.mainvoyagePairing = "";
        $scope.slotswapaccount.swapServiceName = "";
        $scope.slotswapaccount.swapVoyageName = "";
        $scope.slotswapaccount.swapAmount = "";
        $scope.slotswapaccount.dateTranscation = "";
        $scope.slotswapaccount.statusName = "";

        $http.get('app/slotswapaccount/voucher').success(function(datas) {
            $scope.slotswapaccount.slotswapaccountNo = datas.serialCode.serialCode;
        }).error(function(data) {
            logger.logError("Unable to fetch");
        });
    };*/

    // cancel
    

    
    $scope.swapaList = [];
    $http.get('app/slotswapaccount/sector').success(function(datas) {
       
        $scope.swapaList = datas.selectivitybean;
    }).error(function(data) {
        logger.logError("Unable to fetch");
    });

    
    $scope.swapaoperatorList = [];
    $scope.$watch('slotswapaccount.swapaName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

            $http.get('app/slotswapaccount/operator?id=' + newValue).success(function(datas) {
               
                $scope.swapaoperatorList = datas.listbean;

            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }
    });
    
    $scope.swapaoperatorList = [];
    $scope.$watch('slotswapaccount.swapbName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

            $http.get('app/slotswapaccount/operator?id=' + newValue).success(function(datas) {
               
                $scope.swapboperatorList = datas.listbean;

            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }
    });
       
    $scope.$watch('slotswapaccount.swapaoperatorName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

         var obj=   $filter('filter')($scope.copyswapavoyageList, {
                vesseloptr : newValue
            }, true);
         
         $scope.swapavoyageList=obj;
        }
    });
    $scope.$watch('slotswapaccount.swapboperatorName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

         var obj=   $filter('filter')($scope.copyswapbvoyageList, {
                vesseloptr : newValue
            }, true);
         
         $scope.swapbvoyageList=obj;
        }
    });
    $scope.slotswapaccount.slotswapaccountList.swapavoyageList = [];
    $scope.$watch('slotswapaccount.swapaName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

            $http.get('app/slotswapaccount/voyage?id=' + newValue).success(function(datas) {
               
                $scope.swapavoyageList = datas.listbean;
                $scope.copyswapavoyageList =angular.copy(datas.listbean);
            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }
    });
       
    
    $scope.slotswapaccount.slotswapaccountList.swapbvoyageList = [];
    $scope.$watch('slotswapaccount.swapbName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

            $http.get('app/slotswapaccount/voyage?id=' + newValue).success(function(datas) {
               
                $scope.swapbvoyageList = datas.listbean;
                $scope.copyswapbvoyageList =angular.copy(datas.listbean);
            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }
    });
    
   
    
    

    // Status
    $scope.swapweList = [ {
        id : '0',
        text : 'E'
    }, {
        id : '1',
        text : 'W'
    } ];
    
    // Status
    $scope.statusList = [ {
        id : '0',
        text : 'Pending'
    }, {
        id : '1',
        text : 'Completed'
    } ];

    // Validatation Test
    $scope.validate = function(slotswapaccountForm) {
      if (new validationService().checkFormValidity(slotswapaccountForm)) {
            if ($scope.edit) {
                $scope.save($scope.slotswapaccount, slotswapaccountForm);
            } else {

                $scope.update($scope.slotswapaccount, slotswapaccountForm);
            }
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(slotswapaccountForm.$validationSummary), 5000, 'trustedHtml');
        }
    };

    // save
    $scope.save = function(slotswapaccount, slotswapaccountForm) {    
        
        
     
        var totalqtyA = 0;
        var totalqtyB = 0;
        var totalqtyC = 0;
        for(var i=0;i<$scope.slotswapaccount.slotswapaccountList.length;i++){
            
            if($scope.slotswapaccount.slotswapaccountList[i].anationalapp != '' && $scope.slotswapaccount.slotswapaccountList[i].anationalapp != undefined && $scope.slotswapaccount.slotswapaccountList[i].anationalapp != null){
                totalqtyA = totalqtyA + parseInt($scope.slotswapaccount.slotswapaccountList[i].anationalapp); 
                }
            
            if($scope.slotswapaccount.slotswapaccountList[i].bnationalapp != '' && $scope.slotswapaccount.slotswapaccountList[i].bnationalapp != undefined && $scope.slotswapaccount.slotswapaccountList[i].bnationalapp != null){
                totalqtyB = totalqtyB + parseInt($scope.slotswapaccount.slotswapaccountList[i].bnationalapp); 
                }
            
            for(var j=0;j<$scope.slotswapaccount.slotswapaccountList[i].weightslab.length;j++){ 
                if($scope.slotswapaccount.slotswapaccountList[i].weightslab[j].inbnationalapp != '' && $scope.slotswapaccount.slotswapaccountList[i].weightslab[j].inbnationalapp != undefined && $scope.slotswapaccount.slotswapaccountList[i].weightslab[j].inbnationalapp != null){
                    totalqtyC = totalqtyC + parseInt($scope.slotswapaccount.slotswapaccountList[i].weightslab[j].inbnationalapp); 
                    }
            }
            $scope.dummy = totalqtyC;
        }
        $scope.totA = totalqtyA;
        $scope.totB = totalqtyB;
        $scope.totC = $scope.dummy ;
        $scope.totD =($scope.totB + $scope.totC);
        
         if($scope.totD == '' || $scope.totD == undefined || $scope.totD == null || $scope.totD !== $scope.totD) {
                    
                    if($scope.totA == $scope.totB){
                        
                        $http.post('app/slotswapaccount/save', $scope.slotswapaccount).success(function(result) {
        
                            if (result == true) {
                                logger.logSuccess("Saved Successfully!");
                                $state.go("app.finance.transaction.slotswapaccounting.list");
                            } else {
                                logger.logError("Not Saved");
                            }
                        });
                         }else{
                             logger.logError("Please Check Notional Apportionment");
                         }
                   
                }else{
                  
                    if($scope.totA == $scope.totD){
                    
                        $http.post('app/slotswapaccount/save', $scope.slotswapaccount).success(function(result) {
        
                            if (result == true) {
                                logger.logSuccess("Saved Successfully!");
                                $state.go("app.finance.transaction.slotswapaccounting.list");
                            } else {
                                logger.logError("Not Saved");
                            }
                        });
                     }else{
                         logger.logError("Please Check Notional Apportionment");
                     }
                    
                }
        
        
      /*  var totalqty = 0;
        for(var i=0;i< $scope.slotswapaccount.slotswapaccountList.length;i++){
            
         if($scope.slotswapaccount.slotswapaccountList[i].weightslab[i].inbnationalapp != '' && $scope.slotswapaccount.slotswapaccountList[i].weightslab[i].inbnationalapp != undefined && $scope.slotswapaccount.slotswapaccountList[i].weightslab[i].inbnationalapp != null){
         totalqty = totalqty + parseInt($scope.slotswapaccount.slotswapaccountList[i].weightslab[i].inbnationalapp); 
         }
         
        }
        $scope.qtytotal = totalqty;*/
        
       
        
       /* $scope.slotswapaccount.slotswapaccountList
        
        for(var i=0;i<$scope.slotswapaccount.slotswapaccountList.length;i++){
            if(i==0){
                var appA = 0;
                appA = $scope.slotswapaccount.slotswapaccountList[i].anationalapp;
                $scope.cal1 = appA;
                console.log($scope.cal1);
            }else{
                $scope.cal1 =  ($scope.cal1+$scope.cal1) ;
            }
            
           
        }
        
        console.log($scope.cal1);*/
        
        
        //save
        /*$http.post('app/slotswapaccount/save', $scope.slotswapaccount).success(function(result) {

            if (result == true) {
                logger.logSuccess("Saved Successfully!");
                $state.go("app.finance.transaction.slotswapaccounting.list");
            } else {
                logger.logError("Not Saved");
            }
        });*/
        //save ends
    };

});

app.controller('slotswapaccountingEditCtrl', function($scope, $state, $http, ngDialog, logger, $location, $controller, $injector, sharedProperties, toaster, $rootScope, validationService,$filter) {
    $scope.slotswapaccountList2= [];
    $scope.slotswapaccountList1 = [];
    $scope.slotswapaccountList3 =[];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.numPages = 0;
    $scope.isEdit = true;
    $scope.edit1 = true;
    
 // Status
    $scope.swapweList = [ {
        id : '0',
        text : 'E'
    }, {
        id : '1',
        text : 'W'
    } ];
    
    // Status
    $scope.statusList = [ {
        id : '0',
        text : 'Pending'
    }, {
        id : '1',
        text : 'Completed'
    } ];

    //model
    $scope.slotswapaccount={ 
            statusName : '',
            weekselect :'',
            swapaName :'',
            swapaoperatorName:'',
            swapbName:'',
            swapboperatorName:'',
            slotswapaccountList:[
                               {id:0,
                                   avessel:'',                                  
                                   avoyage:'',
                                   aswapwe:'',
                                   astexus:'',
                                   anationalapp:'',
                                   bvessel:'',
                                   bvoyage:'',
                                   bswapbwe:'',
                                   bstexusb:'',
                                   bnationalapp:'',
                                   swapweList:[{
                                        id : '0',
                                        text : 'E'
                                    }, {
                                        id : '1',
                                        text : 'W'
                                    }],
                                weightslab:[{wid:0,
                                    inbvessel:'',
                                    inbvoyage:'',
                                    inbswapwe:'',
                                    inbstexus:'',
                                    inbnationalapp:'',
                                    }]}
                               ]
    }
    
    //model ends
  
    

    var rowId = $location.search().rowId;
    
    if (rowId != '') {
        $scope.slotswapaccount.rowId = rowId;
        
        $http.post('app/slotswapaccount/edit1', rowId).success(function(response) {    
            
            $scope.slotswapaccount.statusName = response.normalbean.statusName;
            $scope.slotswapaccount.weekselect = response.normalbean.weekselect;
            $scope.slotswapaccount.swapaName = response.normalbean.swapaName;
            $scope.slotswapaccount.swapaoperatorName= response.normalbean.swapaoperatorName;
            $scope.slotswapaccount.swapbName= response.normalbean.swapbName;
            $scope.slotswapaccount.swapboperatorName= response.normalbean.swapboperatorName;
            $scope.slotswapaccount.slotswapaccountList = response.normalbean.slotswapaccountList;

        });
        
    }
    

    
    
    // cancel
    $scope.cancel = function() {
        $state.go("app.finance.transaction.slotswapaccounting.list");
    };
    


   

    $scope.addslab=function(row,index){
        

        
        $scope.max=$scope.max+1;
        var json={
            wid:$scope.max,
            inbvessel:'',
            inbvoyage:'',
            inbswapwe:'',
            inbstexus:'',
            inbnationalapp:'',
            swapweList:[{
                id : '0',
                text : 'E'
            }, {
                id : '1',
                text : 'W'
            }]
            
        } 
        if(row.weightslab != null ){
            row.weightslab.push(json); 
        }else{
            $scope.weightslab = [
                           {
                               wid:$scope.max,
                               inbvessel:'',
                               inbvoyage:'',
                               inbswapwe:'',
                               inbstexus:'',
                               inbnationalapp:'',
                               swapweList:[{
                                   id : '0',
                                   text : 'E'
                               }, {
                                   id : '1',
                                   text : 'W'
                               }]
                               
                           
                               
                           }]
            row.weightslab = $scope.weightslab;
        }
     
     
     
    
     
     
    }
    $scope.addRow = function() {     
       
        var chargedata = 
        {
                id:$scope.max,
                weekselect :'',
                avessel:'',                                  
                avoyage:'',
                aswapwe:'',
                astexus:'',
                anationalapp:'',
                bvessel:'',
                bvoyage:'',
                bswapbwe:'',
                bstexusb:'',
                bnationalapp:'',
                swapweList:[{
                    id : '0',
                    text : 'E'
                }, {
                    id : '1',
                    text : 'W'
                }],                
                weightslab:[{
                    wid:0,
                    inbvessel:'',
                    inbvoyage:'',
                    inbswapwe:'',
                    inbstexus:'',
                    inbnationalapp:'',
                    }]}

        $scope.slotswapaccount.slotswapaccountList.push(chargedata);
       
    }
    $scope.removeRow = function() {
        $scope.tablerow = [];
        angular.forEach($scope.slotswapaccount.slotswapaccountList, function(row, index) {
            var check = row.select;
           
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.slotswapaccount.slotswapaccountList = $scope.tablerow;
    };

    
    $scope.swapaList = [];
    $http.get('app/slotswapaccount/sector').success(function(datas) {
       
        $scope.swapaList = datas.selectivitybean;
    }).error(function(data) {
        logger.logError("Unable to fetch");
    });

    
    $scope.swapaoperatorList = [];
    $scope.$watch('slotswapaccount.swapaName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

            $http.get('app/slotswapaccount/operator?id=' + newValue).success(function(datas) {
               
                $scope.swapaoperatorList = datas.listbean;

            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }
    });
    
    $scope.swapaoperatorList = [];
    $scope.$watch('slotswapaccount.swapbName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

            $http.get('app/slotswapaccount/operator?id=' + newValue).success(function(datas) {
               
                $scope.swapboperatorList = datas.listbean;

            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }
    });
       
 
    $scope.slotswapaccount.slotswapaccountList.swapavoyageList = [];
    $scope.$watch('slotswapaccount.swapaName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

            $http.get('app/slotswapaccount/voyage?id=' + newValue).success(function(datas) {
               
                $scope.swapavoyageList = datas.listbean;
                $scope.copyswapavoyageList =angular.copy(datas.listbean);
            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }
    });
       
    
    $scope.slotswapaccount.slotswapaccountList.swapbvoyageList = [];
    $scope.$watch('slotswapaccount.swapbName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

            $http.get('app/slotswapaccount/voyage?id=' + newValue).success(function(datas) {
               
                $scope.swapbvoyageList = datas.listbean;
                $scope.copyswapbvoyageList =angular.copy(datas.listbean);
            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }
    });
    
    $scope.$watch('slotswapaccount.swapaoperatorName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

         var obj=   $filter('filter')($scope.copyswapavoyageList, {
                vesseloptr : newValue
            }, true);
         
         $scope.swapavoyageList=obj;
        }
    });
    $scope.$watch('slotswapaccount.swapboperatorName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

         var obj=   $filter('filter')($scope.copyswapbvoyageList, {
                vesseloptr : newValue
            }, true);
         
         $scope.swapbvoyageList=obj;
        }
    });
    
    $scope.slotswapaccount.slotswapaccountList.swapavesselList = [];
    $scope.$watch('slotswapaccount.slotswapaccountList[0].avoyage', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

            $http.get('app/slotswapaccount/vessel?id=' + newValue).success(function(datas) {
               
                $scope.swapavesselList = datas.listbean;

            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }
    });
    
    $scope.slotswapaccount.slotswapaccountList.swapbvesselList = [];
    $scope.$watch('slotswapaccount.slotswapaccountList[0].bvoyage', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

            $http.get('app/slotswapaccount/vessel?id=' + newValue).success(function(datas) {
               
                $scope.swapbvesselList = datas.listbean;

            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }
    });

   

    $scope.validate = function(slotswapaccountForm) {
        if (new validationService().checkFormValidity($scope.slotswapaccountForm)) {
            if ($scope.isEdit) {
                $scope.update(slotswapaccountForm, $scope.slotswapaccount);
            }
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(slotswapaccountForm.$validationSummary), 555000, 'trustedHtml');
        }
    };

    $scope.update = function(slotswapaccountForm, slotswapaccount) {
        
        var totalqtyA = 0;
        var totalqtyB = 0;
        var totalqtyC = 0;
        for(var i=0;i<$scope.slotswapaccount.slotswapaccountList.length;i++){
            
            if($scope.slotswapaccount.slotswapaccountList[i].anationalapp != '' && $scope.slotswapaccount.slotswapaccountList[i].anationalapp != undefined && $scope.slotswapaccount.slotswapaccountList[i].anationalapp != null){
                totalqtyA = totalqtyA + parseInt($scope.slotswapaccount.slotswapaccountList[i].anationalapp); 
                }
            
            if($scope.slotswapaccount.slotswapaccountList[i].bnationalapp != '' && $scope.slotswapaccount.slotswapaccountList[i].bnationalapp != undefined && $scope.slotswapaccount.slotswapaccountList[i].bnationalapp != null){
                totalqtyB = totalqtyB + parseInt($scope.slotswapaccount.slotswapaccountList[i].bnationalapp); 
                }
            
            if($scope.slotswapaccount.slotswapaccountList[i].weightslab != '' && $scope.slotswapaccount.slotswapaccountList[i].weightslab != undefined && $scope.slotswapaccount.slotswapaccountList[i].weightslab != null){
                for(var j=0;j<$scope.slotswapaccount.slotswapaccountList[i].weightslab.length;j++){ 
                    if($scope.slotswapaccount.slotswapaccountList[i].weightslab[j].inbnationalapp != '' && $scope.slotswapaccount.slotswapaccountList[i].weightslab[j].inbnationalapp != undefined && $scope.slotswapaccount.slotswapaccountList[i].weightslab[j].inbnationalapp != null){
                        totalqtyC = totalqtyC + parseInt($scope.slotswapaccount.slotswapaccountList[i].weightslab[j].inbnationalapp); 
                        }
                }
                $scope.dummy = totalqtyC; 
            }
           
        }
        $scope.totA = totalqtyA;
        $scope.totB = totalqtyB;
        $scope.totC = $scope.dummy;
        $scope.totD =($scope.totB + $scope.totC);
        var a = "NaN";
        
        if($scope.totD == '' || $scope.totD == undefined || $scope.totD == null || $scope.totD !== $scope.totD) {
            
            if($scope.totA == $scope.totB){
                
                $http.post('app/slotswapaccount/update', $scope.slotswapaccount).success(function(response) {
                     if (response == true) {
                         logger.logSuccess("Updated Successfully!");
                         $state.go("app.finance.transaction.slotswapaccounting.list");
                     } else {
                         logger.logError(response.message);
                     }
                 });
                 }else{
                     logger.logError("Please Check Notional Apportionment");
                 }
           
        }else{
          
            if($scope.totA == $scope.totD){
            
            $http.post('app/slotswapaccount/update', $scope.slotswapaccount).success(function(response) {
                 if (response == true) {
                     logger.logSuccess("Updated Successfully!");
                     $state.go("app.finance.transaction.slotswapaccounting.list");
                 } else {
                     logger.logError(response.message);
                 }
             });
             }else{
                 logger.logError("Please Check Notional Apportionment");
             }
            
        }
        
       /* if($scope.totA == $scope.totD){
          
       $http.post('app/slotswapaccount/update', $scope.slotswapaccount).success(function(response) {
            if (response == true) {
                logger.logSuccess("Updated Successfully!");
                $state.go("app.finance.transaction.slotswapaccounting.list");
            } else {
                logger.logError(response.message);
            }
        });
        }else{
            logger.logError("Please Check Notional Apportionment");
        }*/
    };

  

});


app.controller('quotationtablesCtrl', function($scope, $http, $filter, logger) {
    debugger;

    $scope.$watch('slotswapaccount.slotswapaccountList[trIndex].weightslab[wtIndex].inbvoyage', function(newValue, oldValue,$parent) {
        
        
     
        if (newValue != '' && newValue != undefined) {

            $http.get('app/slotswapaccount/vessel?id=' + newValue).success(function(datas) {
                
                $scope.slotswapaccount.slotswapaccountList[$scope.trIndex].weightslab[$parent.wtIndex].inbvessel = datas.listbean[0].text;

            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }

    });
    
 $scope.removeslab=function(wtIndex,slotswapaccount){
        
        $scope.slotswapaccount;
            $scope.tablerow = [];
            var selectedrow;
            var handsonremoveddata=[];
            angular.forEach($scope.slotswapaccount.slotswapaccountList[$scope.trIndex].weightslab, function(row, index) {           
                if (row.select!=true) {
                    $scope.tablerow.push(row);
                   
                } else {
                      
                }
               
            });
           
            angular.forEach($scope.tablerow, function(row, index) {      
                if(index!=0){
                    $scope.tablerow[index].fromweight=$scope.tablerow[index-1].toweight+1;          
                }
                
            });
           
            $scope.slotswapaccount.slotswapaccountList[$scope.trIndex].weightslab= $scope.tablerow;
            
            
           
    }
 
 
 $scope.swapavesselList = [];
 $scope.$watchCollection('slotswapaccount.slotswapaccountList[trIndex].avoyage', function(newValue, oldValue) {
    
     
    if (newValue != '' && newValue != undefined) {

         $http.get('app/slotswapaccount/vessel?id=' + newValue).success(function(datas) {
            
             $scope.slotswapaccount.slotswapaccountList[$scope.trIndex].avessel = datas.listbean[0].text;

         }).error(function(data) {
             logger.logError("Unable to fetch");
         });

     }
 });
 
 
 $scope.swapcvesselList = [];    
 $scope.$watchCollection('slotswapaccount.slotswapaccountList[trIndex].bvoyage', function(newValue, oldValue) {
    
     
     if (newValue != '' && newValue != undefined) {

         $http.get('app/slotswapaccount/vessel?id=' + newValue).success(function(datas) {
            
             $scope.slotswapaccount.slotswapaccountList[$scope.trIndex].bvessel = datas.listbean[0].text;
            
         }).error(function(data) {
             logger.logError("Unable to fetch");
         });

     }
 });

   

});



