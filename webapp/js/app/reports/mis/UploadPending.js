

app.controller('uploadpendingListCtrl', function($controller,sharedProperties,$injector,$scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,validationService,toaster,$stateParams) {
    $scope.dummy = '';
    $scope.dummy1 = '';
    $scope.dummy2 = ''
    
    
    $scope.translo={
            loading_id :'',
            voyage_no:'',
            voyage:'',
            rotationNo:'',
            mlo:'',
            fromdate:'',
            service:'',
            todate:'',
            disRotation:'',
            loadRotation:'',
            loadVoyage:'',
            disVoyage:'',
            filename:'',
            //dummy2:'',
          //  createdDate:'',
       scontainerno:''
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
    
    
    $scope.getList = function() {
        $http.post('app/uploadreport/list' , $scope.translo).success(function(response) {
                $scope.rowCollection = response;
           
        })
};
  $scope.getList();

    $scope.pendingAssignContainer=function(translo){
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
    //  $scope.translo.fromdate = $('#fromdate').val();
     //   $scope.translo.todate = $('#todate').val();
       
        $scope.filename="TSUploadPending"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
        
        $scope.translo.filename="TSUploadPending"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
    /*    $scope.obj={
                headerList:$scope.messageHeaderList,
                bTransReportBean:$scope.translo,
                lTransReportBean:[]
        }*/
        
        $http.post('app/uploadreport/ExcelExport', $scope.translo).success(function(data) {
            

            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        
    }
    
    $scope.getSearchList = function() {
          
       $http.post('app/uploadreport/SearchList',$scope.translo).success(function(datas) {
            console.log(datas);
            $scope.rowCollection = datas;
         
            }).error(function(datas) {
        });
  }

    $http.post('app/uploadreport/voyageNo').success(function(data) {
        
        $scope.voyageList=data;
                        
  });
    $scope.getDropdownvalue = function() {

        $http.get('booking/summary/slot').success(function(datas) {
            $scope.slotList = datas.slotList;     
        });
        
        $http.get('transhipment/summary/getPot').success(function(datas) {
            $scope.potList =datas.potList; 
       });
        $scope.bookingHeaderList=[];
        
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
      
        });
        $http.get('transhipment/summary/vessel?formCode='+$('#form_code_id').val()).success(function(data) {
           // $scope.vesselList = data.vesselList;   
            $scope.messageHeaderList =  data.polPodSummaryHeaderList;
            $scope.bookingHeaderList =  data.bookingSummaryHeaderList;
            
        });
    };
/*    $scope.findbooking=function(transId,bookdtlid){
        
        $http.get('transhipment/summary/bookingsummary?transId=' + transId + '&bookdtlid=' + bookdtlid + '').success(function(data) {
            
                $scope.lBookingSummary = data.lBookingSummary; 
                
                ngDialog.open({
                    template : 'bookingsummary',
                    scope : $scope
                });
            
           
        });
    }
    
    $scope.closeDialog = function() {
        
       
        ngDialog.close();
        
    };*/
    $scope.findbooking = function(transId,bookdtlid){
        $rootScope.transId = transId;
        $rootScope.bookdtlid = bookdtlid;
     /*   $rootScope.onhireDate =onhireDate;
        $rootScope.containerType = containerType;
        $rootScope.containerId =containerId;*/
        $scope.dummy1 = transId;
        $scope.dummy2 = bookdtlid;
       // $scope.dummy2 =createdDate;
      //  $scope.dummy1 = created_date;
/*       $scope.dummy1 = onhireDate;
       $scope.dummy2 = containerType;*/
        $scope.callQCDialogNew($scope,$http, ngDialog, logger,$injector, sharedProperties,$stateParams, toaster,$rootScope);
        };
        
        
        $scope.callQCDialogNew = function($scope,$http, ngDialog, logger,$injector, sharedProperties,$stateParams, toaster,$rootScope){
            ngDialog.open({
            scope: $scope,
            template: 'views/reports/mis/BookingSummaryPopup',
            controller: $controller('poPopupCtrl1', {
            $scope: $scope,
            $http:$http,
            ngDialog:ngDialog,
            logger:logger,
            $injector:$injector,
            sharedProperties:sharedProperties,
            toaster:toaster,
            $rootScope:$rootScope
            }),
            className: 'ngdialog-theme-plain',
            showClose: false,
            closeByDocument: false,
            closeByEscape: false,
            preCloseCallback : $scope.getList
            });

            }
        $scope.closeUpload = function() {
            ngDialog.close();
        }
 
    $scope.view = function(scontainerno){
        $rootScope.scontainerno = scontainerno;
     /*   $rootScope.onhireDate =onhireDate;
        $rootScope.containerType = containerType;
        $rootScope.containerId =containerId;*/
        $scope.dummy = scontainerno;
       // $scope.dummy2 =createdDate;
      //  $scope.dummy1 = created_date;
/*       $scope.dummy1 = onhireDate;
       $scope.dummy2 = containerType;*/
        $scope.callQCDialog($scope,$http, ngDialog, logger,$injector, sharedProperties,$stateParams, toaster,$rootScope);
        };
        
        
        $scope.callQCDialog = function($scope,$http, ngDialog, logger,$injector, sharedProperties,$stateParams, toaster,$rootScope){
            ngDialog.open({
            scope: $scope,
            template: 'views/reports/mis/UploadPendingPopup',
            controller: $controller('poPopupCtrl', {
            $scope: $scope,
            $http:$http,
            ngDialog:ngDialog,
            logger:logger,
            $injector:$injector,
            sharedProperties:sharedProperties,
            toaster:toaster,
            $rootScope:$rootScope
            }),
            className: 'ngdialog-theme-plain',
            showClose: false,
            closeByDocument: false,
            closeByEscape: false,
            preCloseCallback : $scope.getList
            });

            }
        $scope.closeUpload = function() {
            ngDialog.close();
        }

    $scope.Mismatching=function(translo){
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.translo.fromdate = $('#fromdate').val();
        $scope.translo.todate = $('#todate').val();
        
        if($scope.translo.fromdate=='' || $scope.translo.fromdate==undefined || $scope.translo.fromdate==null){
            logger.logError("Please select INVOICE FROM DT ")
        }else if($scope.translo.fromdate=='' || $scope.translo.fromdate==undefined || $scope.translo.fromdate==null){
            logger.logError("Please select INVOICE TO DT ")
        }else{
            
        $scope.filename="TRANSFTTRANSFERAC"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
        
        $scope.translo.filename="TRANSFTTRANSFERAC"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $scope.obj={
                headerList:$scope.messageHeaderList,
                bTransReportBean:$scope.translo,
                lTransReportBean:[]
        }
        
        $http.post('app/transreport/pendingAssignAll', $scope.translo).success(function(data) {
            

            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        }
        
        
    }
    $scope.pendingAssign=function(translo){
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.translo.fromdate = $('#fromdate').val();
        $scope.translo.todate = $('#todate').val();
        
        $scope.filename="TSPendingAssign"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
        
        $scope.translo.filename="TSPendingAssign"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $scope.obj={
                headerList:$scope.messageHeaderList,
                bTransReportBean:$scope.translo,
                lTransReportBean:[]
        }
        
        $http.post('app/transreport/pendingAssign', $scope.translo).success(function(data) {
            

            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        
    }
    $('#fromdateDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    })
    $('#todateDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    })
});

app.controller('poPopupCtrl1', function($scope, $timeout, $stateParams,sharedProperties,toaster,
        $filter, $rootScope, $http, $location, logger, $state, ngDialog,$controller,$injector,validationService) {
    

    $scope.container = {
            containerId:'',
            scontainerno:'',
            containerType : '',
            cmsCode : '',
            statusDate : '',
            depot:'',
            formCode:'',
            blNo:'',
            transId:'',
            bookdtlid:''
            
            
    }
    $scope.rowCollection1 = [];
    $scope.rowCollection2 = [];
    $scope.created_date2=[]


    $scope.test = $rootScope.transId;
     $scope.container.transId = $rootScope.transId;
     
     $scope.test1 = $rootScope.bookdtlid;
     $scope.container.bookdtlid = $rootScope.bookdtlid;
     

         
         $http.get('transhipment/summary/bookingsummary?transId=' +$scope.container.transId + '&bookdtlid=' +$scope.container.bookdtlid + '').success(function(data) {
             
                 $scope.rowCollection1 = data.lBookingSummary; 
               
             
            
         });
    
     $scope.closePopup = function(){
            ngDialog.close();
            $state.reload();
      }
     
    
});
app.controller('poPopupCtrl', function($scope, $timeout, $stateParams,sharedProperties,toaster,
        $filter, $rootScope, $http, $location, logger, $state, ngDialog,$controller,$injector,validationService) {
    

    $scope.container = {
            containerId:'',
            scontainerno:'',
            containerType : '',
            cmsCode : '',
            statusDate : '',
            depot:'',
            formCode:'',
            blNo:''
            
    }
    $scope.rowCollection1 = [];
    $scope.rowCollection2 = [];
    $scope.created_date2=[]


    $scope.test = $rootScope.scontainerno;
     $scope.scontainerno.scontainerno = $rootScope.scontainerno;
     
     $scope.test1 = $rootScope.scontainerno;
     $scope.container.scontainerno = $rootScope.scontainerno;
     
    
     $http.post('app/uploadreport/popuplist?scontainerno=' +$scope.container.scontainerno).success(function(result) {
         $scope.created_date2= result.created_date;
         $scope.rowCollection1 = result.detailList;
         $scope.rowCollection2 = result.grid2;
         
 });
    
     $scope.closePopup = function(){
            ngDialog.close();
            $state.reload();
      }
     
    
});
