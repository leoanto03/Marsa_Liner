
<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-body">
   <br>
   <div>
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
     <div class="panel-body padding-0">
      <div class="table-responsive ">
       <table class="table table-striped table-hover dataTable no-footer">
        <thead class="dataTables-Main-Head">
         <tr>
          <th class="sorting" st-sort="pot">FROM PORT</th>
          <th class="sorting" st-sort="fpod">TO PORT</th>
           <th class="sorting" st-sort="finalpod">FPOD</th>
         </tr>
         <tr>
          <th>
           <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
          </th>
          <th>
           <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
          </th>
             <th>
           <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
          </th>
         </tr>
        </thead>
        <tbody class="dataTables-Main-Body">
         <tr  data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat=" popuppot in displayedCollection">
          
          <td>
           <a ng-click="popupvalue(popuppot)">{{popuppot.pot}}</a>
           
          </td>
          <td>
           <span class="tool-tip-span">{{popuppot.fpod}}</span>
          </td>
            <td>
           <span class="tool-tip-span">{{popuppot.finalpod}}</span>
          </td>
         </tr>
        </tbody>
       </table>
      </div>
     </div>
    </div>
   </div>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
       <i class="fa fa-close"></i>
       Close
      </button>
     </div>
    </div>
   </div>
  </div>
 </div>
</div>