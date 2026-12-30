<div class="modal-header">
 <h3 class="modal-title">I'm a modal!</h3>
</div>
<div class="modal-body">
 <div class="widget-body no-padding" st-table="displayedCollection" st-safe-src="items">
  <div id="dt_basic_wrapper" class="dataTables_wrapper form-inline no-footer">
   <div class="dt-toolbar">
    <div class="col-xs-12 col-sm-6">
     <div id="dt_basic_filter" class="dataTables_filter">
      <label>
       <span class="input-group-addon">
        <i class="glyphicon glyphicon-search"></i>
       </span>
       <input type="search" st-search="" class="form-control" placeholder="" aria-controls="dt_basic">
      </label>
     </div>
    </div>
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info"
     style="width: 100%;">
     <thead>
      <tr role="row">
       <th class="sorting" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-label=" Name: activate to sort column ascending" style="width: 99px;"
        st-sort="quotationNo">Quotation No</th>
       <th class="sorting" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-label=" Name: activate to sort column ascending" style="width: 99px;"
        st-sort="quotatondt">Quotation Date</th>
       <th class="sorting" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-label=" Phone: activate to sort column ascending" style="width: 149px;"
        st-sort="mloName">MLO</th>
       <th class="sorting" tabindex="0" aria-controls="dt_basic" rowspan="1" colspan="1" aria-label=" Phone: activate to sort column ascending" style="width: 149px;"
        st-sort="validFrom">Sector</th>
      </tr>
     </thead>
     <tbody ng-repeat="objTranslationItem in displayedCollection.slice(10, 20) ">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
       <td ng-click="ok(selected.item = objTranslationItem.quotationNo)">{{objTranslationItem.quotationNo}}</td>
       <td>{{objTranslationItem.quotatondt}}</td>
       <td>{{objTranslationItem.mloName}}</td>
       <td>{{objTranslationItem.sector}}</td>
      </tr>
     </tbody>
    </table>
   </div>
  </div>
 </div>
 <div class="modal-footer">
  <button class="btn btn-primary" ng-click="ok()">OK</button>
  <button class="btn btn-warning" ng-click="cancel()">Cancel</button>
 </div>
</div>