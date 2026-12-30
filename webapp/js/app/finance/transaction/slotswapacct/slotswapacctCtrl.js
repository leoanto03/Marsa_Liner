'use strict';
app.controller('slotswapacctAddCtrl', function($scope, $state, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService, validationService,toaster,$timeout,$filter) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.rowCollection1 = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.edit = false;
    $scope.edit1 = true;
    $scope.head = true; 
    $scope.swapweList=[{
        id : '0',
        text : 'E'
    }, {
        id : '1',
        text : 'W'
    }]
    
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
                                   weightslab:[{wid:0,
                                       bvessel:'',
                                       bvoyage:'',
                                       bswapbwe:'',
                                       bstexusb:'',
                                       bnationalapp:'',  
                                    }]}
                               ]
    }
    
    //model ends
    
    $scope.removeSwap=function(sindex,index){
        $scope.slotswapaccount.slotswapaccountList[index].weightslab[sindex];
        var tablerow = [];
        angular.forEach($scope.slotswapaccount.slotswapaccountList[index].weightslab, function(row, rindex) {           
            if (sindex!=rindex) {
                tablerow.push(row);
            } else {

            }
        });
        
        $scope.slotswapaccount.slotswapaccountList[index].weightslab= tablerow;
    }

    $scope.addSwap=function(row,index){
        $scope.max=$scope.max+1;
        var json={
            wid:$scope.max,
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
            }]
            
        } 
        if(row.weightslab != null ){
            row.weightslab.push(json); 
        }else{
            $scope.weightslab = [
                           {
                               wid:$scope.max,
                               bvessel:'',
                               bvoyage:'',
                               bswapbwe:'',
                               bstexusb:'',
                               bnationalapp:'',     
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
                swapweList:[{
                    id : '0',
                    text : 'E'
                }, {
                    id : '1',
                    text : 'W'
                }],                
                weightslab:[{
                    wid:0,
                    bvessel:'',
                    bvoyage:'',
                    bswapbwe:'',
                    bstexusb:'',
                    bnationalapp:'',  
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
        }else{
            $scope.swapavoyageList=angular.copy($scope.copyswapavoyageList);
        }
    });
    $scope.$watch('slotswapaccount.swapboperatorName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

         var obj=   $filter('filter')($scope.copyswapbvoyageList, {
                vesseloptr : newValue
            }, true);
         
         $scope.swapbvoyageList=obj;
        }else{
            $scope.swapbvoyageList=$scope.copyswapbvoyageList;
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

    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
       $scope.checkValidation = function() {
console.log($scope.slotswapaccount);
        var alertmsg = "<ui><h4>Please fill the required fields</h4>";
        var msg = "";
        if ($scope.checkundefined($scope.slotswapaccount.swapaName)) {
            msg = msg + "<li>Main Service :Field is required.</li>";
        }
        if ($scope.checkundefined($scope.slotswapaccount.swapaoperatorName)) {
            msg = msg + "<li>Main Operator :Field is required.</li>";
        }

        if ($scope.checkundefined($scope.slotswapaccount.swapbName)) {
            msg = msg + "<li>Swap Service :Field is required.</li>";
        }
        if ($scope.checkundefined($scope.slotswapaccount.swapboperatorName)) {
            msg = msg + "<li>Swap Operator :Field is required.</li>";
        }
        
        if ($scope.checkundefined($scope.slotswapaccount.statusName)) {
            msg = msg + "<li>Status :Field is required.</li>";
        }
        
     
        angular.forEach($scope.slotswapaccount.slotswapaccountList, function(chargesDetail, index) {
             
            if ($scope.checkundefined(chargesDetail.avoyage)) {
                msg = msg + "<li>Row :" + (index + 1) + "# Main Voyage :Field is required.</li>";
            }
            if ($scope.checkundefined(chargesDetail.aswapwe)) {
                msg = msg + "<li>Row :" + (index + 1) + "# Main Voyage 'E' or 'W' :Field is required.</li>";
            }

            if ($scope.checkundefined(chargesDetail.astexus)) {
                msg = msg + "<li>Row :" + (index + 1) + "# Main Teus :Field is required.</li>";
            }
            if ($scope.checkundefined(chargesDetail.anationalapp)) {
                msg = msg + "<li>Row :" + (index + 1) + "# Main Notional Apportionment :Field is required.</li>";
            }
            if (isNaN(chargesDetail.anationalapp)) {
                msg = msg + "<li>Row :" + (index + 1) + "# Main Notional Apportionment   :Must be a Numeric.</li>";
            }
            if (isNaN(chargesDetail.astexus)) {
                msg = msg + "<li>Row :" + (index + 1) + "# Main Teus  :Must be a Numeric.</li>";
            }
            var todtalnotation=0;
            angular.forEach($scope.slotswapaccount.slotswapaccountList[index].weightslab, function(weightslabdetails, windex) {
                if ($scope.checkundefined(weightslabdetails.bvoyage)) {
                    msg = msg + "<li>Row :" + (index + 1) + "# Swap Voyage :Field is required.</li>";
                }
                if ($scope.checkundefined(weightslabdetails.bswapbwe)) {
                    msg = msg + "<li>Row :" + (index + 1) + "#Swap Voyage 'E' or 'W' :Field is required.</li>";
                }

                if ($scope.checkundefined(weightslabdetails.bstexusb)) {
                    msg = msg + "<li>Row :" + (index + 1) + "# Swap Teus :Field is required.</li>";
                }
                if ($scope.checkundefined(weightslabdetails.bnationalapp)) {
                    msg = msg + "<li>Row :" + (index + 1) + "# Swap Notional Apportionment :Field is required.</li>";
                }
                  
                if (isNaN(weightslabdetails.bnationalapp)) {
                    msg = msg + "<li>Row :" + (index + 1) + "# Swap Notional Apportionment :Must be a Numeric .</li>";
                }else{
                    todtalnotation=todtalnotation+parseFloat(weightslabdetails.bnationalapp);
                }
                if (isNaN(weightslabdetails.bstexusb)) {
                    msg = msg + "<li>Row :" + (index + 1) + "# Swap Teus :Must be a Numeric.</li>";
                }
            });
       
            if (!isNaN(todtalnotation) && !isNaN(chargesDetail.astexus) && parseFloat(todtalnotation)!=chargesDetail.anationalapp) {
                msg = msg + "<li>Row :" + (index + 1) + "# Apportionment not matching Main Voyage and Swap Voyage.</li>";
            }
           

        });
        alertmsg = alertmsg + msg + "</ui>";
        if ($scope.checkundefined(msg)) {
            return '';
        } else {
            return alertmsg;
        }

    } 
       var rowId = $location.search().rowId;
       
       if (rowId != '' && rowId!=undefined && rowId!=null) {
           $scope.slotswapaccount.rowId = rowId;
           $scope.edit=true;
           $http.get('app/slotswapaccount/sector').success(function(datas) {
               
               $scope.swapaList = datas.selectivitybean;
           $http.post('app/slotswapaccount/edit1', rowId).success(function(response) {    
               
               $scope.slotswapaccount.statusName = response.normalbean.statusName;
               $scope.slotswapaccount.weekselect = response.normalbean.weekselect;
               $scope.slotswapaccount.swapaName = response.normalbean.swapaName;
               $scope.slotswapaccount.swapaoperatorName= response.normalbean.swapaoperatorName;
               $scope.slotswapaccount.swapbName= response.normalbean.swapbName;
               $scope.slotswapaccount.swapboperatorName= response.normalbean.swapboperatorName;
               $scope.slotswapaccount.slotswapaccountList = response.normalbean.slotswapaccountList;

           });
           }).error(function(data) {
               logger.logError("Unable to fetch");
           });
           
       }else{
           $scope.edit=false;
           $scope.swapaList = [];
           $http.get('app/slotswapaccount/sector').success(function(datas) {
              
               $scope.swapaList = datas.selectivitybean;
           }).error(function(data) {
               logger.logError("Unable to fetch");
           });
       }
       
       
     
    $scope.validate = function(slotswapaccountForm) {
        
        var alertmsg = $scope.checkValidation(); 
        if ($scope.checkundefined(alertmsg)) {
            if (!$scope.edit) {
            $scope.save($scope.slotswapaccount, slotswapaccountForm);
            }else{
                $scope.update($scope.slotswapaccount, slotswapaccountForm);
            }            
        } else {
            logger.logError(alertmsg);
        }
      
    };

    // save
    $scope.save = function(slotswapaccount, slotswapaccountForm) {    
        $http.post('app/slotswapaccount/save', $scope.slotswapaccount).success(function(result) {
        
                            if (result.success == true) {
                                logger.logSuccess("Saved Successfully!");
                                $state.go("app.finance.transaction.slotswapaccounting.list");
                            } else {
                                logger.logError("Not Saved");
                            }
       });
                        
          
    };
    $scope.update = function(slotswapaccount, slotswapaccountForm) {    
        $http.post('app/slotswapaccount/update', $scope.slotswapaccount).success(function(result) {
        
                            if (result == true) {
                                logger.logSuccess("Updated Successfully!");
                                $state.go("app.finance.transaction.slotswapaccounting.list");
                            } else {
                                logger.logError("Not Saved");
                            }
       });
                        
          
    };
});


app.controller('swapaccountSwapTblCtrl', function($scope, $http, $filter, logger) {
    $scope.$watch('slotswapaccount.slotswapaccountList[trIndex].weightslab[wtrIndex].bvoyage', function(newValue, oldValue,$parent) {  
        if (newValue != '' && newValue != undefined) {
            $http.get('app/slotswapaccount/vessel?id=' + newValue).success(function(datas) {
                
                $scope.slotswapaccount.slotswapaccountList[$scope.$parent.$parent.$index].weightslab[$scope.$index].bvessel = datas.listbean[0].text;

            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }

    });
});
app.controller('swapaccountTblCtrl', function($scope, $http, $filter, logger) {
    debugger;

    $scope.$watch('slotswapaccount.slotswapaccountList[trIndex].weightslab[wtrIndex].inbvoyage', function(newValue, oldValue,$parent) {  
        if (newValue != '' && newValue != undefined) {
            $http.get('app/slotswapaccount/vessel?id=' + newValue).success(function(datas) {
                
                $scope.slotswapaccount.slotswapaccountList[$scope.trIndex].weightslab[$parent.wtIndex].inbvessel = datas.listbean[0].text;

            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }

    });
    
  
 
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



