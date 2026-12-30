'use strict';
app.controller('stackcostcopyCtrl', function($scope, $rootScope,$stateParams,$state, $http, logger, $log, ngDialog, $modal, $location, $timeout, $filter, utilsService,validationService,toaster) {

    $scope.stackcost={
            mlo:'',
            m20:0.0,
            d20:0.0,
            r20:0.0,
            oog40:0.0,
            validfrom:'',
            m40:0.0,
            d40:0.0,
            r40:0.0,
            ri20:0.0,
            validto:'',
            m45:0.0,
            d45:0.0,
            oog20:0.0,
            ri40:0.0,
            imco5140:0.0,
            imco5120:0.0,
            stackCostId:'',
            imco20:0.0,
            imco40:0.0,
            payer:'',
            activitytype:'FULL'
    }
 
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });
 $scope.clearData=function(obj){
        
        if(obj=='MLO'){
            $scope.stackcost.mlo='';
            $('#mlo_id .selectivityId').click();
        }else if(obj=='PAYER'){
            $scope.stackcost.payer='';
            $('#payer_id .selectivityId').click();
        }
      
       
    }
 $scope.payerList=[];
 $scope.$watch('stackcost.mlo', function(newValue, oldValue) {
     if (newValue != '' && newValue != undefined) {
         $http.post('app/Quotation/getPayerForMLO', newValue).success(function(datas) {
             $scope.payerList = datas;
         }).error(function(data) {

         });
     } else {

     }
 });

   
    $scope.mloList =[];
    $scope.dropdown=function(){
        $scope.edit=false;
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        }); 
    }
    $scope.editdata=function(){
        $scope.id = $stateParams.stackcostId;
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        $http.post('app/stackCost/editStackCost',$scope.id).success(function(editdatas) {         
            
            $http.post('app/Quotation/getPayerForMLO', editdatas.mlo).success(function(datasp) {
                $scope.payerList = datasp;
                $scope.stackcost = editdatas;
               
            }).error(function(data) {

            });
        }).error(function(data) {

        }); 
        }).error(function(data) {

        }); 
        
    }
    $scope.functiondata = function() {
        $scope.id = $stateParams.stackcostId;
        if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
            $scope.editdata();
            $scope.edit = true;
        } else {
            $scope.edit = false;
           
        }
    }
    $scope.functiondata();
   
    
    $scope.cancel=function(){
        $location.path("/stackcost/list");   
    }
     
 
    
    
    $scope.save=function(){
      
        var myURL = 'app/stackCost/add';
        $http({
            url : myURL,
            data : $scope.stackcost,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
    
          if(data.success){           
              $location.path("/stackcost/list");
            logger.logSuccess("Stack Cost Added Successfully");
 
          }else{
              logger.logSuccess("Unable to save Stack Cost");
          }
        }).error(function(data) {
            logger.logSuccess("Unable to Save");
        });

    }
    
    
    
    $scope.submit = function() {
        $scope.stackcost.validfrom = $('#validFrom').val();
        $scope.stackcost.validto = $('#validTo').val();
        if (new validationService().checkFormValidity($scope.stackcostForm)) {
            $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.stackcostForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
      

});
app.controller('stackcostaddCtrl', function($scope, $rootScope,$stateParams,$state, $http, logger, $log, ngDialog, $modal, $location, $timeout, $filter, utilsService,validationService,toaster) {
    $scope.stackcost={
            mlo:'',
            m20:0.0,
            d20:0.0,
            r20:0.0,
            oog40:0.0,
            validfrom:'',
            m40:0.0,
            d40:0.0,
            r40:0.0,
            ri20:0.0,
            validto:'',
            m45:0.0,
            d45:0.0,
            oog20:0.0,
            ri40:0.0,
            imco5140:0.0,
            imco5120:0.0,
            stackCostId:'',
            imco20:0.0,
            imco40:0.0,
            payer:'',
            activitytype:'FULL',
            invoiceDt:''
    }
 
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });
 $scope.clearData=function(obj){
        
        if(obj=='MLO'){
            $scope.stackcost.mlo='';
            $('#mlo_id .selectivityId').click();
        }else if(obj=='PAYER'){
            $scope.stackcost.payer='';
            $('#payer_id .selectivityId').click();
        }
      
       
    }
 $scope.payerList=[];
 $scope.$watch('stackcost.mlo', function(newValue, oldValue) {
     if (newValue != '' && newValue != undefined) {
         $http.post('app/Quotation/getPayerForMLO', newValue).success(function(datas) {
             $scope.payerList = datas;
         }).error(function(data) {

         });
     } else {

     }
 });

 $scope.checkundefined = function(value) {
     var invalid = false;
     if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
         invalid = true;
     }
     return invalid;

 }
 
 $rootScope.uploadFile = function(element) {
     $scope.excelfile = element.files[0];
 }
 $scope.files = [];
 $scope.stackcost.files = [];
 $scope.adduploadfiles = function() {
     var obj = []

     if ($scope.checkundefined($scope.excelfile)) {
         logger.logError("Please select the file");
     } else {
         obj = $filter('filter')($scope.stackcost.files, {
             filename : $scope.excelfile.name
         }, true);
     }
     if (obj != undefined && obj.length > 0) {
         logger.logError($scope.excelfile.name + " same file already added");
     } else {
         $scope.files.push($scope.excelfile);
         $scope.stackcost.files.push({
             filename : $scope.excelfile.name,
             filepath : '',
             quotation : ''
         });

     }

 }
 $scope.deleteuploadfiles = function(filename) {
     $scope.tempfiles = [];
     $scope.tempfilename = [];
     angular.forEach($scope.files, function(row, index) {
         if (filename != row.name) {
             $scope.tempfiles.push(row);
         }

     });

     angular.forEach($scope.stackcost.files, function(row, index) {
         if (filename != row.filename) {
             $scope.tempfilename.push(row);
         }

     });
     $scope.files = $scope.tempfiles;
     $scope.stackcost.files = $scope.tempfilename;

 }
   
    $scope.mloList =[];
    $scope.dropdown=function(){
        $scope.edit=false;
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        }); 
    }
    $scope.editdata=function(){
        $scope.id = $stateParams.stackcostId;
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        $http.post('app/stackCost/editStackCost',$scope.id).success(function(editdatas) {         
            
            $http.post('app/Quotation/getPayerForMLO', editdatas.mlo).success(function(datasp) {
                $scope.payerList = datasp;
                $scope.stackcost = editdatas;
                if ($scope.stackcost.invoiceDt != null && $scope.stackcost.invoiceDt != undefined && $scope.stackcost.invoiceDt != '') {
                    $scope.disabled =true;
                }
             }).error(function(data) {

            });
        }).error(function(data) {

        }); 
        }).error(function(data) {

        }); 
        
    }
    $scope.functiondata = function() {
        $scope.id = $stateParams.stackcostId;
        if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
            $scope.editdata();
            $scope.edit = true;
            $scope.disabled =false;
          
        } else {
            $scope.disabled =false;
            $scope.edit = false;
            $scope.dropdown();
        }
    }
    $scope.functiondata();
   
    
    $scope.cancel=function(){
        $location.path("/stackcost/list");   
    }
    $scope.submitupdate = function() {
        $scope.stackcost.validfrom = $('#validFrom').val();
        $scope.stackcost.validto = $('#validTo').val();
        if (new validationService().checkFormValidity($scope.stackcostForm)) {
            $scope.update();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.stackcostForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
    $scope.save=function(){
      
        var myURL = 'app/stackCost/add';
        $http({
            url : myURL,
            data : $scope.stackcost,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            if(data.success){  
                if ($scope.files.length > 0) {

                    angular.forEach($scope.files, function(files, index) {
                        var frmData = new FormData();
                        frmData.append("file", files);
                        frmData.append("quotation", data.code);
                        $.ajax({
                            type : "POST",
                            url : "app/Quotation/saveuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                            }
                        });
                    });

                }
                      
                $location.path("/stackcost/list");
                logger.logSuccess("Stack Cost Added Successfully");
     
              }
           else{
              logger.logSuccess("Unable to save Stack Cost");
          }
        }).error(function(data) {
            logger.logSuccess("Unable to Save");
        });

    }
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
    }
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
    
    $scope.update=function(){
        $scope.stackcost.validfrom = $('#validFrom').val();
        $scope.stackcost.validto = $('#validTo').val();
        var invoicecheck=false;
        var invoiceDt='';
        if ($scope.stackcost.invoiceDt != null && $scope.stackcost.invoiceDt != undefined && $scope.stackcost.invoiceDt != '') {
            var fromDate = $scope.stackcost.invoiceDt;
            var toDate = $scope.stackcost.validto;
            var from = fromDate.split("/");
            var to = toDate.split("/");
            toDate = new Date(to[2], to[1] - 1, to[0]);
            fromDate = new Date(from[2], from[1] - 1, from[0]);
            if (toDate < fromDate) {
                invoicecheck = true;
                invoiceDt = $scope.stackcost.invoiceDt;
             }
        }
        if (invoicecheck) {
            ngDialog.openConfirm({
                template :

                ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + '  Invoice already generated with valid date (' + invoiceDt + ') . System not allow to change date before the invoice date ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                '    <button class="btn btn-danger" ng-click="closeThisDialog()">CLOSE</button>' + '  </div>',
                plain : true,
                scope : $scope
            }).then(function(value) {
                
            }, function(reject) {
                console.log(reject);

            });
        }else{
        var myURL = 'app/stackCost/update';
        $http({
            url : myURL,
            data : $scope.stackcost,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            if(data.success){  
            if ($scope.files.length > 0) {

                angular.forEach($scope.files, function(files, index) {
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("quotation", $scope.stackcost.stackCostId);
                    $.ajax({
                        type : "POST",
                        url : "app/Quotation/saveuploadfile",
                        data : frmData,
                        contentType : false,
                        processData : false,
                        success : function(result) {
                        }
                    });
                });

            }
                  
              $location.path("/stackcost/list");
            logger.logSuccess("Stack Cost Updated Successfully");
 
          }else{
              logger.logSuccess("Unable to update Stack Cost");
          }
        }).error(function(data) {
            logger.logSuccess("Unable to Save");
        });
        }

    }
    
    $scope.submit = function() {
        $scope.stackcost.validfrom = $('#validFrom').val();
        $scope.stackcost.validto = $('#validTo').val();
        if (new validationService().checkFormValidity($scope.stackcostForm)) {
            $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.stackcostForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
      
});
    
app.controller('stackcostCtrl', function($scope, $rootScope,$state, $http, logger, $log, ngDialog, $modal, $location, $timeout, $filter, utilsService,validationService,toaster,$controller, $window,$stateParams) {
	
    $scope.customerList = [];
    $scope.hideBreadcrumb = true;
    $scope.hideEditIcon=true;
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.add=function(){
        $location.path("/stackcost/add");   
    }

    $scope.stackCostlist = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.vesselList = []; 

        var url = 'app/stackCost/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;

        $http.get(url).success(function(data) {
            console.log("data to display list")
            console.log(data)
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lStackCostBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lStackCostBean);
                
            }

            if ($scope.rowCollection.length == 0) {
                $scope.showEmptyLabel = true;

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    $scope.stackCostlist();
    
    
 // excel export
    $scope.excel=function(){
        $http.post("app/stackCost/generateExcel?formCode=" +$('#form_code_id').val()).success(function(response) {
         debugger;
        $("#exportXl").bind('click', function() {
        });
        $('#exportXl').simulateClick('click');
        
        logger.logSuccess("Exported successfully!");
    
                }).error(function(result) {
             logger.logError("Error Please Try Again");
         });
                       $.fn.simulateClick = function() {   return this.each(function() {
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
    
 var StackCostBean =
    {
       toDate: '',
       customer: '',
       amount: '',
       stackCostId: '',
       fromDate: '',
           isEdit : false,
           deactive : false,

   }
    
    
 

 $scope.save = function(StackCostBean) {
        
     if (new validationService().checkFormValidity($scope.Stackcostform)) {
         var SaveData = $scope.StackCostBean;
         console.log("Save Detail");
         console.log(SaveData);
         
         var myURL = 'app/stackCost/add';
         $http({
             url : myURL,
             data : SaveData,
             method : 'post',
             dataType : 'json',
             headers : {
                 'Accept' : 'application/json',
                 'Content-Type' : 'application/json'
             }
         }).success(function(data) {
     
           if(data){
               console.log("data after save")
               console.log(data)
                $state.reload();
             logger.logSuccess("Stack Cost Added Successfully");
  
           }
         }).error(function(data) {
             logger.logSuccess("Unable to Save");
         });
 
} else{
    toaster.pop('error', "Please fill the required fields", 
            logger.getErrorHtmlNew($scope.Stackcostform.$validationSummary), 555000, 'trustedHtml');
               }

            
 };
 $scope.deleteRow = function(stackCostId) {
     
     ngDialog.openConfirm().then(function() {
         var url = 'app/stackCost/delete?stackCostId=' + stackCostId;

         $http.get(url).success(function(result) {
             
             console.log("inside delete");
             console.log(result);
             if (result.success) {
                 logger.logSuccess("Stack Cost deleted successfully");
                 $state.reload();
             } else {
                 if(result.message!=''){
                     logger.logError(result.message);
                 }else{
                     logger.logError("Error in Delete Stack cost");
                 }
                

             }

         }).error(function(result) {
             logger.logError("Error Please Try Again");

         })
     }, function(reason) {
         console.log('Modal promise rejected. Reason: ', reason);
     });
     

  

 }
 
 $scope.deActivate = function(stackCostId) {
	 $scope.StackCostBean.stackCostId = stackCostId;
		ngDialog.open({
						scope: $scope,
						template: 'popUpDeActivateStack',
						controller: $controller('deactivatectrl', {
							$stateParams: $stateParams,
							$scope: $scope,
							$timeout: $timeout,
							$rootScope: $rootScope,
							$http: $http,
							$location: $location,
							logger: logger,
							utilsService: utilsService,
							$state: $state,
							$window: $window
						}),
						showClose: false,
						closeByDocument: false,
						closeByEscape: false,
						preCloseCallback: $scope.getTranslationListUtil
					});
					
	}


  $scope.cancel = function()
  {
      $scope.StackCostBean.toDate = ''
      $scope.StackCostBean.customer = ''
      $scope.StackCostBean.amount = ''
      $scope.StackCostBean.fromDate = ''

  }
 
 $scope.StackCostBean =
 {
    toDate: '',
    customer: '',
    amount: '',
    stackCostId: '',
    fromDate: '',
    isEdit : false,
    deactive : '',

}
 
 $scope.editStockList = function(stackCostId) {
     
     $location.path("/stackcost/edit/"+stackCostId);   
     
   
     }
 $scope.copyRow = function(stackCostId) {
     
     $location.path("/stackcost/copy/"+stackCostId);   
     
   
     }
 
 $scope.update = function(StackCostBean) {
     if (new validationService().checkFormValidity($scope.Stackcostform)) { 
     var updateData = $scope.StackCostBean;
     console.log("Save Detail");
     console.log(updateData);
     
 
     
     var myURL = 'app/stackCost/update';
     $http({
         url : myURL,
         data : updateData,
         method : 'post',
         dataType : 'json',
         headers : {
             'Accept' : 'application/json',
             'Content-Type' : 'application/json'
         }
     }).success(function(data) {

         
       if(data){
           console.log("data after update")
           console.log(data)
            $state.reload();
         logger.logSuccess("Stack Cost Updated Successfully");

       }
       else{
           logger.logError("Stack Cost NOt Updated!");
       }
     }).error(function(data) {
         logger.logSuccess("Unable to update");
     });
 
     } else{
         toaster.pop('error', "Please fill the required fields", 
                 logger.getErrorHtmlNew($scope.Stackcostform.$validationSummary), 555000, 'trustedHtml');
                    }
        
 }
       

});
app.controller('deactivatectrl', function($stateParams, $timeout,$scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog) {

$scope.StackCostBean.deactive = 'true';
$scope.bean = $scope.StackCostBean;
	$scope.confirm = function() {
		
		 var updateData = $scope.bean;
		 var myURL = 'app/stackCost/stackDeactivate';
     $http({
         url : myURL,
         data : updateData,
         method : 'post',
         dataType : 'json',
         headers : {
             'Accept' : 'application/json',
             'Content-Type' : 'application/json'
         }
     }).success(function(data) {

         
       if(data){
		   logger.logSuccess("Stack DeActivated!");
		   $state.reload();
       }
       else{
           logger.logError("Stack NOt DeActivated!");
       }
     }).error(function(data) {
         logger.logSuccess("Unable to DeActivate");
     });
     
		ngDialog.close();
	}
	
	
	});

