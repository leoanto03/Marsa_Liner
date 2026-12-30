<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default">
        <div class="panel-heading font-bold" style="background:#7266ba; color:white;">
            KPI Evaluation Details - {{doc.esCode}}
            <button type="button" class="close" ng-click="closePopup()" style="color:white; opacity:1;">&times;</button>
        </div>
        <div class="panel-body">
            <form class="form-horizontal">
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group">
                            <label class="col-md-5 control-label font-bold">Entity :</label>
                            <div class="col-md-7"><p class="form-control-static">{{doc.entity}}</p></div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label font-bold">Frequency :</label>
                            <div class="col-md-7"><p class="form-control-static">{{doc.efreq}}</p></div>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="form-group">
                            <label class="col-md-5 control-label font-bold">Scheme Name :</label>
                            <div class="col-md-7"><p class="form-control-static">{{doc.schemeName}}</p></div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label font-bold">Validity :</label>
                            <div class="col-md-7"><p class="form-control-static">{{doc.validFrom}} to {{doc.validTill}}</p></div>
                        </div>
                    </div>
                </div>

                <div class="table-responsive m-t-md">
                    <table class="table table-bordered table-condensed bg-white">
                        <thead>
                            <tr style="background:#eee;">
                                <th class="text-center">S.No</th>
                                <th>KPI Category</th>
                                <th class="text-right">Weightage (%)</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr ng-repeat="row in doc.kpiCatDtl">
                                <td class="text-center">{{$index + 1}}</td>
                                <td>{{row.kpiCategories}}</td>
                                <td class="text-right">{{row.percentage}} %</td>
                            </tr>
                        </tbody>
                    </table>
                </div>

                <div class="form-actions text-center m-t-md">
                    <button class="btn btn-danger btn-sm" type="button" ng-click="closePopup()">
                        <i class="fa fa-close"></i> Close
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>