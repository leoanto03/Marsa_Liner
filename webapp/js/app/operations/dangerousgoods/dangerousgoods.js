'use strict';
app.controller('dangerousGoodsCtrl', function($scope,$controller, $rootScope, ngDialog, $http, $location, $timeout,logger, utilsService, $state, sharedProperties, $window) {
 
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    
    	var today = new Date();
	    var dd = today.getDate();
	    var mm = today.getMonth()+1;

	    var yyyy = today.getFullYear();
	    if(dd<10){
	        dd='0'+dd
	    } 
	    if(mm<10){
	        mm='0'+mm
	    } 
	    
 	    var currentDate = dd+'/'+mm+'/'+yyyy;
 	    
var now = new Date();
var firstDayOfMonth = new Date(now.getFullYear(), now.getMonth(), 1);

var dd1 = firstDayOfMonth.getDate();
var mm1 = firstDayOfMonth.getMonth() + 1;
if (dd1 < 10) {
    dd1 = '0' + dd1;
}
if (mm1 < 10) {
    mm1 = '0' + mm1;
}
var fromDt = dd1 + "/" + mm1 + "/" + firstDayOfMonth.getFullYear();

	  
    
    $scope.dgtktBean = {
 	 fromDate:'',
	 toDate:'',
	 userId :'',
	 filePath:'',
     fileName:'',
     status:'Pending'
	
   }
   
     $scope.dgtktBean.fromDate = fromDt;
     $scope.dgtktBean.toDate = currentDate;
   
 $http.post('app/dashboard/getUserObj').success(function(datas) {
          $scope.dgtktBean.userId = datas.userId;
       // $scope.companyCode = datas.companyCode;
    }).error(function(datas) {
    });
 
 
 	$scope.statusList = [
	                       {id: 'ALL', text: 'ALL'},
	             	       {id: 'Pending', text: 'Pending'},
 	             	       {id: 'Opened', text: 'Opened'},
 	             	       {id: 'Follow', text: 'Following'}, 
	             	       {id: 'Approved', text: 'Approved'}, 
	             	       {id: 'Rejected', text: 'Rejected'},
	             	       {id: 'autoClose', text: 'Auto-Closed'},
	             	       {id: 'Pending Approval', text: 'Owners Pending Approval'},
	             	       {id: 'Approval Received', text: 'Owners Approval Received'}
 	             	 ];
    
    
    $scope.search = function(){
	
         $scope.testVal = 555;
          $scope.rowCollection = [];
             $http.post('app/dangerousGoods/tktList',$scope.dgtktBean).success(function(data) {

                $scope.rowCollection = data.tktList;
                 $scope.testVal = data.testVal;
               
            })
     }
     $scope.search();
 
    
     $scope.SyncMailGenTkt = function() {
        var url = 'app/dangerousGoods/SyncMailGenTkt';
        $http.get(url).success(function(data) {
             if (data.success == true ) {
	
                logger.logSuccess(data.message);

            }else {
	
	logger.logError(data.message);
}
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
    $scope.exportExcel = function(dgtktBean) {
                  if($scope.dgtktBean.fromDate != null && $scope.dgtktBean.fromDate != '' && $scope.dgtktBean.toDate !=null && $scope.dgtktBean.toDate != '')
                {

            $http.post('app/dangerousGoods/generateExcelReport', $scope.dgtktBean).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.dgtktBean.filePath="filePath/"+data.fileName;
                    $scope.dgtktBean.fileName=data.fileName;
                    $timeout(function(){
	 $('#excelExportDG').simulateClick('click')
	 
	 },100);
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
                }else{
                    if($scope.dgtktBean.toDate !='' || $scope.dgtktBean.fromDate == ''){
                        logger.logError("Please select the FromDate  ");
                }else if($scope.dgtktBean.toDate =='' && $scope.dgtktBean.fromDate != ''){
                        logger.logError("Please select the ToDate  ");
                }
                }
                   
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
    
    
    $scope.resetButton = function() {
       
           $scope.dgtktBean.fromDate = fromDt;
          $scope.dgtktBean.toDate = currentDate;
         $scope.dgtktBean.status = 'Pending'
        $scope.search();
     }
     
     
      // remove to the real data holder
    $scope.deleteRow = function(dNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/dangerousGoods/deleteTkt';
            $http({
                method : 'post',
                url : myURL,
                data : dNo,
            }).success(function(data) {
                if (data == true) {
	
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist!");
                }
            }).error(function(data) {
                logger.logError("Error in Delete!");
            });
        });

    };
    
     $scope.follow = function(tktNo) {
    	 $scope.dgtkt = tktNo;
    	 
    	 
     ngDialog.open({
         scope : $scope,
          template : 'views/operations/dangerousgoods/dgUpdateFollowremarks.jsp',
          controller : $controller('dgFollowCtrl', {
          $scope : $scope,
        }),
            className : 'ngdialog-theme-plain',
              showClose : false,
                  closeByDocument : false,
                   closeByEscape : true
           });
		}
		
		 
$scope.followView =  function (tkt){
	 
	 $scope.followDetails = [];
	 $scope.dgTkt = "";
	   $http.get('app/dangerousGoods/getFollowDetails?tkt='+tkt)
	   .success(function(data) {
                  
                  $scope.dgTkt = tkt;
                $scope.followDetails=data.followDetails;
            }).error(function(datas) {
    });
             
	  ngDialog.open({
         scope : $scope,
          template : 'views/operations/dangerousgoods/followRemarksView.jsp',
          controller : $controller('dgRemarksCtrl', {
          $scope : $scope,
        }),
            className : 'ngdialog-theme-plain',
              showClose : false,
                  closeByDocument : false,
                   closeByEscape : true
           });
	 
}
   

});


app.controller('dgFollowCtrl', function($scope, $http, ngDialog, logger,toaster, $rootScope,$filter,$timeout){
     
    $scope.popupCancel = function() {
        ngDialog.close();
     };
     
     $scope.dgFollowup = {
 	followupRemarks:'',
 	dgTktNo:''
	 
}
     
     $scope.updateRemarks = function(tktno, followupRemarks) {

$scope.dgFollowup.dgTktNo = tktno;
$scope.dgFollowup.followupRemarks = followupRemarks;

if ($scope.dgFollowup.followupRemarks  != null && $scope.dgFollowup.followupRemarks != ""){
	

       $http.post('app/dangerousGoods/updateRemarks',  $scope.dgFollowup).success(function(result) {
         if (result.success == true) {
               logger.logSuccess("Remarks Updated successfully!");
                 $scope.popupCancel();
       } else {
               logger.logError("Error in update Remarks !");
           }
        }).error(function(result) {
           console.log("data" + result);
       });
 }else {
	
	 logger.logError("Remarks Should  not Empty...");
}

    };
     
     
    
});




app.controller('dgRemarksCtrl', function($scope, $http, ngDialog, logger,toaster, $rootScope,$filter,$timeout){
     
    $scope.popupCancel = function() {
        ngDialog.close();
     };
     
     
     
     
    
});
 
 
