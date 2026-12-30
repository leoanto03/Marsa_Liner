<div class="row">
 <div class="col-sm-12 col-md-1 col-md-offset-4 padding-right-0">
  <select class="pagination-bottom-select input-sm form-control inline v-middle"  ng-model="itemsByPage" convert-to-number>
   <option value="50">50</option>
   <option value="100">100</option>
   <option value="150">150</option>
   <option value="300">300</option>
   <option value="500">500</option>
   <option value="999999">All</option>
  </select>
 </div>
 <div class="col-sm-12 col-md-7">
  <div st-items-by-page="itemsByPage" st-pagination="" st-template="pagination.custom"></div>
 </div>
</div>
