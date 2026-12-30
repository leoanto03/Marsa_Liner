<style>
.ngdialog-content {
    width: 70% !important;
    margin: 80px auto !important; /* increase this value as needed */
    padding: 0 !important;
}
</style> 
<div class="panel panel-default panel-default-form">
   <div class="panel-heading font-bold" style="background:#5a5a8a; color:white; margin-bottom: 0; padding-bottom: 0; border-bottom: 0;">
    VIEW COMPARISON OF VOYAGE DAYS
    </div>
    <div class="panel-body" style="padding: 0;">
        <div class="table-responsive">
            <table class="table table-striped b-light" style="margin: 0;">
                <thead>
                    <tr>
                        <th>Job No</th>
                        <th>First ETA</th>
                        <th>Last ETD</th>
                        <th>Days (Voyage Profitability Report)</th>
                        <th>Days (Voyage Hire Details)</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>{{voyprofrep.jobNo}}</td>
                        <td>{{eta}}</td>
                        <td>{{sailingDate}}</td>
                        <td>{{voyageTotalDays}}</td>
                        <td>{{proforma}}</td>
                    </tr>
                </tbody>
            </table>
        </div>
        <div class="text-right" style="margin: 10px 15px 10px 0;">
            <button class="btn btn-danger" ng-click="closePopup()">Close</button>
        </div>
    </div>
</div>