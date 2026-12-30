app.controller('inclosAccountlistCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {
    $scope.closeact={
            voyage:'',
            wkfromdate:'',
            wktodate:'',
            fintodate:'',
            finfromdate:''
    };
    
    
    $('#toDateDp').datetimepicker({
        format : 'DD/MM/YYYY'
    })

    $('#fromdateDP').datetimepicker({
        format : 'DD/MM/YYYY'
    })
    
      $('#fromdatefDP').datetimepicker({
        format : 'DD/MM/YYYY'
    })

    $('#toDatefDp').datetimepicker({
        format : 'DD/MM/YYYY'
    })

   $("#toDateDp").on("dp.change", function(e) {
        $scope.closeact.wktodate = $('#wktodate').val();
    });

    $("#fromdateDP").on("dp.change", function(e) {
        $scope.closeact.wkfromdate = $('#wkfromdate').val();
    });
    $("#fromdatefDP").on("dp.change", function(e) {
        $scope.closeact.fintodate = $('#fintodate').val();
    });

    $("#toDatefDp").on("dp.change", function(e) {
        $scope.closeact.finfromdate = $('#finfromdate').val();
    });

    $scope.voyageData = function() {

        $('#voyage').selectivity({
            ajax : {
                url : 'app/deadFreightQuotation/voyage',
                dataType : 'json',
                minimumInputLength : 3,
                quietMillis : 250,
                params : function(term, offset) {
                    return {
                        voyage : term,
                        page : 1 + Math.floor(offset / 30)
                    };
                },
                processItem : function(item) {
                    return {
                        id : item.id,
                        text : item.text
                    };
                },
                results : function(data, offset) {
                    return {
                        results : data.commonUtilityBean,
                        more : (offset + data.commonUtilityBean.length > data.total_count)
                    };
                }
            },
            allowClear : true,
            showSearchInputInDropdown : false,
            placeholder : ' ',
            templates : {
                resultItem : function(item) {
                    return (

                    '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + item.text + '</l>' + '</div>'

                    );
                }
            }
        });

        $('#voyage').on('selectivity-selected', function(obj) {
           
            $scope.closeact.voyage = obj.id;
        }).find(':text').blur(function() {
            var value = $(this).val();
            if (value.length == 0) {
                $scope.closeact.voyage = '';
                
            }
        });

    
    }
    
    $scope.changeType=function(accountClosingForm){
        $scope.closeact();
    }
    
    
    $scope.dropdownvalue=function(){
        $scope.voyageData();
    }
});
