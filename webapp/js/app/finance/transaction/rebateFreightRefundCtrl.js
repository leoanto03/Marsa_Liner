'use strict';
     app.controller('rebateFreightRefundListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$filter,sharedProperties,$state) {

         $scope.pageCounters = [ 10,15, 25, 50, 75, 100, 125,150 ];
         $scope.index=[];
         $scope.checked = [];
         var index="";
         $scope.itemsByPage = 150;
         $scope.hideUploadIcon=true;
       
         //Add
         $scope.add = function(){
             $state.go('app.finance.transaction.rebatefreightrefund.add',{isedit:false});
         };
         $scope.edit = function(vesselInfoId){
         //    alert(disbursementAcctCode);
             $state.go('app.finance.transaction.rebatefreightrefund.edit',{vesselInfoId:vesselInfoId,isedit:true});
         };
         
         $scope.getVesselInformationList = function() {
             $scope.dataLoopCount = 0;
             $scope.showEmptyLabel = false;
             $scope.from = 0;
             $scope.to = 100;
             $scope.rowCollection = [];

             var url = 'app/rebatefreightrefund/list?limit=' + $scope.from + '&offset=' + $scope.to;
             $http.get(url).success(function(data) {
                 console.log(data);
                 if (data.success == true) {
                     $scope.rowCollection = $scope.rowCollection.concat(data.rebateFreightRefundBeanList);
                 }
             });
         };

         $scope.getVesselInformationList();
        
         
    });
     
     app.factory("GetDropDownValues", function($http) {
         var list = [];

         return {
           getVessel: function() {
               $http.get('app/disbursementaccounting/getVessel').success(function(datas) {
                   console.log("vessel");
                   console.log(datas);
                  list= datas;
               }).error(function(data) {
               });

             return list;
           },
           first: function() {
             return list;
           }
         };
       });
 
     
     
     app.controller('rebateFreightRefundAddCtrl', function($scope,$timeout, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$filter,sharedProperties,$state,$stateParams,GetDropDownValues) {
         $scope.RebateFreightRefund = {
                 customerCode:'',
                 customerName:'',
                 fromDate:'',
                 toDate:'',
                 slabVolume:'',
                 slabRevenue:'',
                 slabPeriod:'',
                 exceptionPortsExcluded:'',
                 exceptionInvoicesExcluded:'',
                 exceptionOthers:'',
                 portsExcluded:'',
                 invoicesExcluded:'',
                 oneOffRate:'',
                 oneOffSailings:'',
                 rebateApproved:'N',
                 Remarks:'',
                 slabsVolumeBasedList:[],
                 slabsBasedPeriodList:[],      
                /* credittables: [],
                 credittables1: []*/
                
 
         };    
         
         
         $('#tb_fromDate').datetimepicker({
             format : 'DD/MM/YYYY'
         });
         
         $('#tb_toDate').datetimepicker({
             format : 'DD/MM/YYYY'
         });
         $('.dt_from').datetimepicker({
             format : 'DD/MM/YYYY'
         });
         
         $('.dt_to').datetimepicker({
             format : 'DD/MM/YYYY'
         });
         
         $('#from0').datetimepicker({
             format : 'DD/MM/YYYY'
             });
         
         $http.get('app/rebatefreightrefund/getDropDownList').success(function(datas) {
             console.log("vessel");
             console.log(datas);
            
             $scope.customerList= datas.customerList;
             $scope.invoiceList= datas.invoiceList;
             $scope.voyageList= datas.voyageList;
             $scope.quotationList= datas.quotationList;
             $scope.portList= datas.portList;
         }).error(function(data) {
         });
     //    $scope.vesselList=    GetDropDownValues.getVessel();
//alert(UserService.first());
         var crtable =  {
             select : '',             
             from:'',
             to:'',             
             value:'',
             percentage:'',
             currencyCode:'',
             currencyName:''

           
          };          
       var crtable1 =  {
               select : '',                
               from:'',
               to:'',              
               value:'',
               percentage:'',
               currencyCode:'',
               currencyName:''
          };    
      // alert(typeof($stateParams.isedit));
       //if($stateParams.isedit=='false'){
      //     alert("tbl load");
          $scope.RebateFreightRefund.slabsVolumeBasedList.push(crtable);    
          $scope.RebateFreightRefund.slabsBasedPeriodList.push(crtable1);   
     //  }
          $scope.isEdit='false';
        // $scope.isEdit =$stateParams.isedit;
         $scope.tempDropDownObj={};
         $('.datetimepick').datetimepicker({
             format : 'DD/MM/YYYY',
         });
         
         $timeout(function() {
             $('#tb_from0').datetimepicker({
                 format : 'DD/MM/YYYY'
                 })
          /*   $('#tb_from'+len).on("dp.change", function(e) {
                 var to = $('#tb_from'+len).val();
                 var date = to.split("/");
                 to = new Date(date[2], date[1] - 1, date[0]);

                 var from = e.date._d;
                 if (to < from) {
                     logger.logError("Please Select Valid From less then  Valid To");
                     $('#tb_from'+len).val('')
                 }

             });*/
                 $('#tb_to0').datetimepicker({
                 format : 'DD/MM/YYYY'
                 });
               /*  $('#tb_to'+len).on("dp.change", function(e) {
                     var from = $('#tb_to'+len).val();
                     var date = from.split("/");
                     from = new Date(date[2], date[1] - 1, date[0]);
                     var to = e.date._d;
                     if (to < from) {
                         logger.logError("Please Select Valid To greater then  Valid From");
                         $('#todate'+len).val('')
                     }

                 });*/
                 
               /*  $('#tb_to'+len).on("dp.change", function(e) {
                     var to = $('#todate'+i).val();
                     var dates = to.split("/");
                     to = new Date(dates[2], dates[1] - 1, dates[0]);

                     var from = e.date._d;
                     if (to > from) {
                         logger.logError("Please Select Valid From Greater then previous  Valid To");
                         $('#tb_to'+len).val('')
                     }

                 });*/

                 
                 
             }, 500);
        $scope.submit = function(vesselInformationForm) {
       //      $validationProvider.validate(disbursementAccountingForm).success($scope.success).error($scope.error);
             $scope.save();
         };
         /*      var $validationProvider = $injector.get('$validation');
         // Callback method
         $scope.success = function(message) {
             console.log('Success ' + message);
            $scope.save();
         };

         $scope.error = function(message) {
             console.log('Error ' + message);
             console.log(sharedProperties.getErrorObject());
             logger.logErrorHtml(sharedProperties.getErrorObject());
         };*/
         $scope.save = function() {
             console.log("save");
             angular.forEach($scope.RebateFreightRefund.slabsBasedPeriodList, function(row, index) {
                 row.from =$('#from'+index).val();
                 row.to =$('#to'+index).val();
             });
             $scope.RebateFreightRefund.fromDate=$('#fromDate').val();
             $scope.RebateFreightRefund.toDate=$('#toDate').val();
             $scope.RebateFreightRefund.slabVolume =$scope.RebateFreightRefund.slabVolume ? 'Y' : 'N';
             $scope.RebateFreightRefund.slabRevenue =$scope.RebateFreightRefund.slabRevenue ? 'Y' : 'N';
             $scope.RebateFreightRefund.slabPeriod =$scope.RebateFreightRefund.slabPeriod ? 'Y' : 'N';
             $scope.RebateFreightRefund.exceptionPortsExcluded =$scope.RebateFreightRefund.exceptionPortsExcluded ? 'Y' : 'N';
             $scope.RebateFreightRefund.exceptionInvoicesExcluded =$scope.RebateFreightRefund.exceptionInvoicesExcluded ? 'Y' : 'N';
             $scope.RebateFreightRefund.exceptionOthers =$scope.RebateFreightRefund.exceptionOthers ? 'Y' : 'N';
             $scope.RebateFreightRefund.rebateApproved =$scope.RebateFreightRefund.rebateApproved=='Y' ? 'Y' : 'N';
            
             console.log($scope.RebateFreightRefund);
             if($scope.isEdit=='false'){
                // alert("save");
                 $http.post('app/rebatefreightrefund/save', $scope.RebateFreightRefund).success(function(result) {
                     console.log("result:::::::rebate infor save:::::::::::");
                     console.log(result);
                     if(result) {
                         logger.logSuccess("Saved successfully!");
                         $location.path('finance/rebatefreightrefund/list');
                     } else {
                         logger.logError("Error in save");
                     }
                 }).error(function(result) {
                     console.log("data" + result);
                 });
            }else{
                $http.post('app/rebatefreightrefund/update', $scope.RebateFreightRefund).success(function(result) {
                    console.log("result:::::::vessel infor save:::::::::::");
                    console.log(result);
                    if(result) {
                        logger.logSuccess("Saved successfully!");
                        $location.path('finance/rebatefreightrefund/list');
                    } else {
                        logger.logError("Error in vessel infor");
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });
             }
           
         };
         
         $scope.$watch('RebateFreightRefund.customerCode', function(newValue, oldValue) {          
             $scope.invoiceList=[];
         //    $scope.freightTax.tdsNatureCode='';
                  if(newValue != ''){              
                      $scope.getInvoiceList($scope.RebateFreightRefund.customerCode);
                  }
              });
         $scope.getInvoiceList = function(customerCode) {     
             $http.post('app/rebatefreightrefund/getInvoiceList', customerCode).success(function(data) {
                 console.log("invoice Lsit");
                 console.log(data);
                 $scope.invoiceList = data.invoiceList;
             }).error(function(data) {
             });

         };
         
     $scope.editVesselInfo = function() {
        // alert($stateParams.isedit);
        
            if($stateParams.isedit=='true'){
              //  alert("vessel info="+$stateParams.vesselInfoId);
             //   alert("if edit");
                $http.post('app/rebatefreightrefund/edit', $stateParams.vesselInfoId).success(function(data) {
                    console.log("edit");
                    console.log(data);    
                    console.log(data.slabsBasedPeriodList);
                    $scope.RebateFreightRefund=data;
                    
                   
                }).error(function(data) {
                });
            } 
     }
        $scope.editVesselInfo();
 
             
           
            //add Row 
         $scope.addRow = function(tables) {    
             console.log(tables);
     //      var len = tables.length;
           var table = {
                   select : '',                     
                   from:'',
                   to:'',                  
                   value:'',
                   percentage:'',
                   currencyCode:'',
                   currencyName:''
           };
           tables.push(table);
         };
         $http.get('app/disbursementaccounting/currency').success(function(datas) {
             $scope.currencyList = datas;
         }).error(function(data) {
         });
         $scope.addRow1 = function(tables) {
             
             var len = $scope.RebateFreightRefund.slabsBasedPeriodList.length;
             var i=len-1;
             var table = {
                     select : '',                      
                     from:'',
                     to:'',                     
                     value:'',
                     percentage:'',
                     currencyCode:'',
                     currencyName:''
             };
            
             $scope.RebateFreightRefund.slabsBasedPeriodList.push(table);
             
             
             $timeout(function() {
                 $('#tb_from'+len).datetimepicker({
                     format : 'DD/MM/YYYY'
                     })
                 $('#tb_from'+len).on("dp.change", function(e) {
                     var to = $('#tb_from'+len).val();
                     var date = to.split("/");
                     to = new Date(date[2], date[1] - 1, date[0]);

                     var from = e.date._d;
                     if (to < from) {
                         logger.logError("Please Select Valid From less then  Valid To");
                         $('#tb_from'+len).val('')
                     }

                 });
                     $('#tb_to'+len).datetimepicker({
                     format : 'DD/MM/YYYY'
                     });
                     $('#tb_to'+len).on("dp.change", function(e) {
                         var from = $('#tb_to'+len).val();
                         var date = from.split("/");
                         from = new Date(date[2], date[1] - 1, date[0]);
                         var to = e.date._d;
                         if (to < from) {
                             logger.logError("Please Select Valid To greater then  Valid From");
                             $('#todate'+len).val('')
                         }

                     });
                     
                     $('#tb_to'+len).on("dp.change", function(e) {
                         var to = $('#todate'+i).val();
                         var dates = to.split("/");
                         to = new Date(dates[2], dates[1] - 1, dates[0]);

                         var from = e.date._d;
                         if (to > from) {
                             logger.logError("Please Select Valid From Greater then previous  Valid To");
                             $('#tb_to'+len).val('')
                         }

                     });

                     
                     
                 }, 500);
         }
            /* angular.forEach($scope.RebateFreightRefund.slabsBasedPeriodList, function(row, index) {
                 console.log(index);
                 
                $('#tb_to'+index).datetimepicker({
                     format : 'DD/MM/YYYY'
                 }) 
                 $('#tb_from'+index).datetimepicker({
                     format : 'DD/MM/YYYY'
                 }) 
                
                 });
                                      
           };*/
           $scope.removeRow22 = function(table) {
          
           
           angular.forEach(table, function(row, index) {
               var check = row.select;// $('#section' + index + ':checked').val();
               console.log(check);
               if (check) {
                   console.log("if");
                   row.remove(index);
               } else {

               }
           });
           }
         //remove Row
         $scope.removeRow = function(table) {
             $scope.tablerow = [];
             angular.forEach(table, function(row, index) {
                 var check = row.select;// $('#section' + index + ':checked').val();
                 //console.log(check);
                 if (check == undefined || check == "") {
                     console.log("if");
                     $scope.tablerow.push(row);
                 } else {

                 }
             });
             $scope.RebateFreightRefund.slabsVolumeBasedList=$scope.tablerow;
         };
         $scope.removeRow1 = function(table) {
             $scope.tablerow = [];
             angular.forEach(table, function(row, index) {
                 var check = row.select;// $('#section' + index + ':checked').val();
                 console.log(index);
                 if (check == undefined || check == "") {
                     $scope.tablerow.push(row);
                 } else {

                 }
             });
             $scope.RebateFreightRefund.slabsBasedPeriodList = $scope.tablerow;
             angular.forEach($scope.RebateFreightRefund.slabsBasedPeriodList, function(row, index) {
                
                     $('#tb_to'+index).datetimepicker({
                         format : 'DD/MM/YYYY'
                     }) 
                     $('#tb_from'+index).datetimepicker({
                         format : 'DD/MM/YYYY'
                     }) 
                 });
         };
         

         $scope.cancel = function() {
             $location.path("finance/rebatefreightrefund/list");
         };
         
     });
