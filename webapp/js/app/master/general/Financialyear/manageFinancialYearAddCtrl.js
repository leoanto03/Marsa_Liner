'use strict';
app.controller('financialYearAddCtrl', function($scope, $rootScope,sharedProperties,$injector,logger,$http, $location,utilsService,validationService,toaster) {
    $scope.finYear = {
            fyFrom :'',
            fyTo :'',
            iscurrent :'',
            fyId :'',
            fyShortId :'',
            companyCode :'',
            companyName :'',
            remarks :''
        };

    $scope.companyList = [];
    $scope.isEdit = false;

    $('#st_date').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $('#ed_date').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $scope.calculateExpDate = function(str){
        debugger;
        var expDate="";
        if( /^\d{2}\/\d{2}\/\d{4}$/i.test( str ) ) {

            var parts = str.split("/");
            var day = parts[0] && parseInt( parts[0], 10 );
            var month = parts[1] && parseInt( parts[1], 10 );
            var year = parts[2] && parseInt( parts[2], 10 );
            var duration = parseInt( 1, 10);

            if( day <= 31 && day >= 1 && month <= 12 && month >= 1 ) {

                var expiryDate = new Date( year, month - 1, day );
                expiryDate.setFullYear( expiryDate.getFullYear() + duration );

                var day = ( '0' + expiryDate.getDate() ).slice( -2 );
                var month = ( '0' + ( expiryDate.getMonth() + 1 ) ).slice( -2 );
                var year = expiryDate.getFullYear();

                expDate = day + "/" + month + "/" + year;

            } else {
                // display error message
            }
        }
        return expDate;
}


    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.finYear.fyFrom = today;
    $scope.finYear.fyTo = $scope.calculateExpDate(today);

    $scope.onSubmit = function(financialYear,finYear) {
        debugger;

        if (new validationService().checkFormValidity(financialYear)) {
                $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields",
                    logger.getErrorHtmlNew(financialYear.$validationSummary), 5000, 'trustedHtml');
        }
    };

    $scope.save = function() {
        debugger;

        if($scope.isEdit==false){

            $http.post('app/financialyear/save',  $scope.finYear).success(function(data) {
                if (data == true) {
                    logger.logSuccess("Financial Year Saved successfully!");
                    $location.path("/general/finyear");
                }else{
                    logger.logError("Unable to Save");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        }
        else{
            $http.post('app/financialyear/update', $scope.finYear).success(function(result) {
                if (result) {
                    logger.logSuccess("Financial Year Updated successfully!");
                    $location.path("/general/finyear");
                } else {
                    logger.logError("Error! Financial Year Not Updated");
                }
            }).error(function(data) {
                console.log("data" + data);
            });

        }
    };

    $scope.cancel = function() {
        $location.path("/general/finyear");
    };



    /*
    *
    * Edit Functionality
    * */

   var finId = $location.search().finId;
   debugger;
   if (finId != undefined) {
       console.log("Edirtt ;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;");
       $scope.isEdit = true;
      $http.get('app/financialyear/getDataforEdit?finId=' + finId).success(function(data) {
           debugger;
           console.log("Edit data ");
           console.log(data);
           $scope.finYear = data;

       }).error(function(data) {
           logger.logError("Unable to Get Data");
       });

   } else {
       $scope.isEdit = false;
   }


   $scope.validateAmount = function(e) {
       if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57)) {
           //display error message
           $("#errmsg").html("Digits Only").show().fadeOut("slow");
                  return false;
       }
   };

});

