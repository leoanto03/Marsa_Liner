app.controller('ittformatCtrl', function($scope, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {
    $scope.hideBreadcrumb = true;
    $scope.hideEditIcon=true;
    $scope.hideUploadIcon=true;
    $scope.uploadpopup = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'ittfileupload',
            scope : $scope
        });
    };
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $rootScope.upload = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];

        var frmData = new FormData();
        frmData.append("file", excelfile);
        $.ajax({
            type : "POST",
            url : "app/ittformat/uploadfile",
            data : frmData,
            contentType : false,
            processData : false,
            success : function(result) {
                if (result.success==true) {
                    logger.logSuccess(result.message);                   
                } else {
                    logger.logError(result.message);
                }

            }

        });

    }
    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };
    $scope.itt={
            inboundCarrier:'',
            lineCode:'',
            containerNo:'',
            outboundCarrier:'',
            stackCode:'',
            accountof:''
    }
    $scope.resetData=function(){
        $scope.itt={
                inboundCarrier:'',
                lineCode:'',
                containerNo:'',
                outboundCarrier:'',
                stackCode:'',
                accountof:''
        }
        $scope.rowCollection=[];
    }
    $scope.accountOfList=[];
    $scope.getAccountOfList = function() {
        var data = {};
        data["id"] = "MARSALINER";
        data["text"] = "MARSALINER";
        $scope.accountOfList.push(data);
        data = {};
        data["id"] = "IWS";
        data["text"] = "IWS";
        $scope.accountOfList.push(data);
        data = {};
        data["id"] = "JV";
        data["text"] = "JV";
        $scope.accountOfList.push(data);
        data = {};
        data["id"] = "DPW";
        data["text"] = "DPW";
        $scope.accountOfList.push(data);      
         
    }
    $scope.downloadNewFile = function() {
        $("#tbnewExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbnewExport').simulateClick('click');
    }
    $scope.getAccountOfList();
    $scope.rowCollection = [];
    $scope.getData=function(){
        $http.post('app/ittformat/list', $scope.itt).success(function(data) {
            $scope.rowCollection = [];
            $scope.rowCollection = data.littformatBean;

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    
    $scope.bulkDelete=function(){     
        var obj = $filter('filter')($scope.rowCollection, {
            select : true
        },true);
        
        if(obj==undefined || obj==null || obj.length==0){
            logger.logError("Please select atleast one record to delete");
            return false;
        }
        var data={littformatBean:obj}
        $http.post('app/ittformat/bulkdelete', data).success(function(data) {
            if (data.success==true) {
                logger.logSuccess(data.message);   
                $scope.getData();
            } else {
                logger.logError(data.message);
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    $scope.excelExport = function() {
      
               var d = new Date();
               var n = d.getMinutes();
               var s = d.getSeconds();
               var mon=Number(d.getMonth())+1;
               var day=d.getDate();
               var yr=d.getFullYear();
               var ms=d.getMilliseconds();
              
               
               $scope.filename="ITT_EXCEL"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
               
               $scope.itt.filename="ITT_EXCEL"+day+""+mon+""+yr+""+n+""+s+""+ms;
               
           
               $http.post('app/ittformat/excelexport',$scope.itt).success(function(result) {                 
                   $('#exportXl').remove();
                   $('.excelexport').append('<div id="exportXl"></div>');
                 var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                       
                          $('#exportXl').append(file);
                          $("#tbExcelExport").bind('click', function() {
                          });
                          $('#tbExcelExport').simulateClick('click');
                   
                   }).error(function(data) {
                       logger.logError("Error Please Try Again");
                   });
     
           
       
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
});
 