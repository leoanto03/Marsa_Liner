'use strict';
app.controller('freshbillofladdingListCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.emptyobject = {};

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.emptyObject = {};
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;

    $scope.emptyobject = {};
    $scope.getTranslationList = function(limit, offset) {
        var url = 'app/freshbillofladding/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log("list");
            console.log(data);

            if (data.success == true && !utilsService.isUndefinedOrNull(data.lFreshBillOfLaddingResultBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lFreshBillOfLaddingResultBean);
                console.log($scope.rowCollection);
            }

        }).error(function(data) {

            logger.logError("Error Please Try Again");
        });

        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
        sharedProperties.setObject($scope.emptyObject);

    };

    $scope.getTranslationList();
    $scope.hideEditIcon=true;
$scope.showPdf=true;
 
    // remove to the real data holder
    $scope.deleteRow = function(billNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/freshbillofladding/delete';
            $http({
                method : 'post',
                url : myURL,
                data : billNo,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Fresh BOL Deleted Successfully");
                } else {
                    logger.logError("Error in Fresh BOL !");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Fresh BOL !");
            });
            console.log('Modal promise resolved. Value: ');
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    $scope.add = function() {
        $state.go('app.operations.documentation.freshbillofladding.add');
    };
    $scope.edit = function(blno) {
           $location.path("/documentation/freshbillofladding/documentation/freshbillofladding/edit/" + blno);    

   } 
    $scope.view = function(blno) {
        $location.path("/documentation/freshbillofladding/documentation/freshbillofladding/view/" + blno);    

} 
    
    $scope.downloadSamplePdf=function(){
         $scope.billData = {
                billNo : '',
                mloName : '',
                agent : '',
                vesselId : '',
                vesselName : '',
                pol : '',
                carriage : '',
                marksandnumbers : '',
                grossweight : '',
                frightdetail : '',
                shipperName : '',
                consignee : '',
                voyage2 : '',
                pod : '',
                fright : '',
                noofpackers : '',
                mesurement : '',
                payerref : '',
                notify : '',
                service : '',
                place : '',
                recept : '',
                descofgoods : '',
                temp : '',
                shipper1:'',
                shipper1:'',
            };
        $http.post('app/freshbillofladding/samplePDF', $scope.billData).success(function(data) {
            console.log(data)
          if (data.success == true) {
              
             
                  $("#tbPdfExport").bind('click', function() {
                      // alert('clicked');

                  });
                  $("#tbPdfExport").simulateClick('click');
               
          
               // $window.open('filePath/BillOfLadding.pdf', 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
              }
          else
              {
              logger.logError("File does not exists");
              }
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
