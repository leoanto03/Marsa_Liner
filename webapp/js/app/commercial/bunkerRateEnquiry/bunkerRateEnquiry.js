
app.controller('bunkerRateEnquiry', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {

    $scope.rowCollection = [];
    $scope.BunkerEnquiry = {
        supplierName : '',
        bunkerRequestNo : '',
        qdate : '',
        fueloil : '',
        gasoil : '',
        miscellaneous : '',
        remarks : '',
        fobarging : '',
        gobarging : '',
        fo_radio : '',
        go_radio : '',
        vendorCode : '',
        vendorCurrCode : '',
        vendorExgRate : ''

    }

    $scope.getList = function() {
        var url = 'bunkerEnquiry/list';

        $http.get(url).success(function(data) {

            $scope.rowCollection = $scope.rowCollection.concat(data.lBunkerEnquiry);
            console.log(data);
            sharedProperties.setObject($scope.emptyObject);

            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
            console.log($scope.showEmptyLabel);
        }).error(function(data) {

            logger.logError("Please Try Again");
        });

    }

    $scope.getList();

    $scope.add = function() {
       
        $state.go('app.commercial.bunkerEnquiry.add');
    }

    $scope.edit = function(obj) {
         console.log(obj.quotationId);
        $location.url('/bunkerRateEnquiry/edit?quotationId='+ obj.quotationId);

    }

    $scope.deleteRow = function(QuotationId) {

        var deleteBunkerQuotation = $window.confirm('Are you sure you want to delete?');

        if (deleteBunkerQuotation) {
            var url = 'bunkerEnquiry/delete?QuotationId=' + QuotationId;

            $http.get(url).success(function(result) {
                if (result) {
                    logger.logSuccess("Data Deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Data Not Deleted ");

                }

            }).error(function(result) {
                logger.logError("Error Please Try Again");

            })
        } else {
            logger.logError("Error Please Try Again");
        }

    }
    
    $scope.clickInvoiceMail = function(QuotationId) {
       // alert( QuotationId);
        //var deleteBunkerQuotation = $window.confirm('Do you want to send mail?');
            var myURL = 'bunkerEnquiry/mail';
            $http({
                method : 'post',
                url : myURL,
                data : QuotationId,
            }).success(function(data) {
                if (data) {
                    logger.logSuccess("Mail sent successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in Mail sending !");
                }
            }).error(function(data) {
                logger.logError("Error in Mail sending !");
            });
   };


});

